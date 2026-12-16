import { HttpErrorResponse } from '@angular/common/http';
import { Injectable, computed, inject, signal } from '@angular/core';
import { Observable, catchError, finalize, tap, throwError } from 'rxjs';
import { AuthService } from '../../../core/services/auth.service';
import { Reserva, ReservaRequest } from '../models/reserva.model';
import { ReservasApiService } from './reservas-api.service';

@Injectable({ providedIn: 'root' })
export class ReservasStateService {
  private readonly api = inject(ReservasApiService);
  private readonly authService = inject(AuthService);

  private readonly _reservasMap = signal<ReadonlyMap<number, Reserva>>(new Map());
  private readonly _loading = signal(false);
  private readonly _saving = signal(false);
  private readonly _error = signal<string | null>(null);

  readonly loading = this._loading.asReadonly();
  readonly saving = this._saving.asReadonly();
  readonly error = this._error.asReadonly();

  readonly reservas = computed(() => Array.from(this._reservasMap().values()));

  readonly misReservas = computed(() => {
    const userId = this.authService.currentUser()?.id;
    if (!userId) return [];
    return this.reservas().filter((r) => r.usuarioId === userId);
  });

  loadReservas(): void {
    this._loading.set(true);
    this._error.set(null);

    this.api
      .getAll()
      .pipe(finalize(() => this._loading.set(false)))
      .subscribe({
        next: (lista) => {
          const nextMap = new Map<number, Reserva>();
          for (const item of lista) {
            nextMap.set(item.id, item);
          }
          this._reservasMap.set(nextMap);
        },
        error: () => this._error.set('No se pudieron cargar las reservas.'),
      });
  }

  createReserva(payload: ReservaRequest): Observable<Reserva> {
    this._saving.set(true);
    this._error.set(null);

    return this.api.create(payload).pipe(
      tap((created) => this.upsert(created)),
      catchError((err: unknown) => {
        this._error.set(this.resolveErrorMessage(err, 'No se pudo crear la reserva.'));
        return throwError(() => err);
      }),
      finalize(() => this._saving.set(false))
    );
  }

  updateReserva(id: number, payload: ReservaRequest): Observable<Reserva> {
    this._saving.set(true);
    this._error.set(null);

    return this.api.update(id, payload).pipe(
      tap((updated) => this.upsert(updated)),
      catchError((err: unknown) => {
        this._error.set(this.resolveErrorMessage(err, 'No se pudo actualizar la reserva.'));
        return throwError(() => err);
      }),
      finalize(() => this._saving.set(false))
    );
  }

  cancelarReserva(id: number): Observable<void> {
    this._saving.set(true);
    this._error.set(null);

    return this.api.cancelar(id).pipe(
      tap(() => {
        this._reservasMap.update((current) => {
          const next = new Map(current);
          const existing = next.get(id);
          if (existing) {
            next.set(id, { ...existing, estado: 'CANCELADA' });
          }
          return next;
        });
      }),
      catchError((err: unknown) => {
        this._error.set(this.resolveErrorMessage(err, 'No se pudo cancelar la reserva.'));
        return throwError(() => err);
      }),
      finalize(() => this._saving.set(false))
    );
  }

  private upsert(reserva: Reserva): void {
    this._reservasMap.update((current) => {
      const next = new Map(current);
      next.set(reserva.id, reserva);
      return next;
    });
  }

  private resolveErrorMessage(err: unknown, fallback: string): string {
    if (err instanceof HttpErrorResponse) {
      if (err.status === 409) return 'La habitación no está disponible en esas fechas.';
      if (err.status === 403) return 'No tienes permiso para modificar esta reserva.';
      if (err.status === 404) return 'La reserva no existe o ya fue cancelada.';
    }
    return fallback;
  }
}