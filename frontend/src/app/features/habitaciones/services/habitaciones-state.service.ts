import { Injectable, computed, inject, signal } from '@angular/core';
import { Observable, catchError, finalize, tap, throwError } from 'rxjs';
import { Habitacion, HabitacionRequest } from '../models/habitacion.model';
import { HabitacionesApiService } from './habitaciones-api.service';

@Injectable({ providedIn: 'root' })
export class HabitacionesStateService {
  private readonly api = inject(HabitacionesApiService);

  private readonly _habitacionesMap = signal<ReadonlyMap<number, Habitacion>>(new Map());
  private readonly _loading = signal(false);
  private readonly _saving = signal(false);
  private readonly _error = signal<string | null>(null);

  readonly loading = this._loading.asReadonly();
  readonly saving = this._saving.asReadonly();
  readonly error = this._error.asReadonly();

  readonly habitaciones = computed(() =>
    Array.from(this._habitacionesMap().values()).sort((a, b) => a.numero - b.numero)
  );

  readonly disponibles = computed(() =>
    this.habitaciones().filter((h) => h.estadoHabitacion === 'DISPONIBLE')
  );

  loadHabitaciones(): void {
    this._loading.set(true);
    this._error.set(null);

    this.api
      .getAll()
      .pipe(finalize(() => this._loading.set(false)))
      .subscribe({
        next: (list) => {
          const nextMap = new Map<number, Habitacion>();
          for (const item of list) {
            nextMap.set(item.id, item);
          }
          this._habitacionesMap.set(nextMap);
        },
        error: () => this._error.set('No se pudieron cargar las habitaciones.'),
      });
  }

  createHabitacion(payload: HabitacionRequest): Observable<Habitacion> {
    this._saving.set(true);
    this._error.set(null);

    return this.api.create(payload).pipe(
      tap((created) => this.upsert(created)),
      catchError((err) => {
        this._error.set('No se pudo crear la habitación.');
        return throwError(() => err);
      }),
      finalize(() => this._saving.set(false))
    );
  }

  updateHabitacion(id: number, payload: HabitacionRequest): Observable<Habitacion> {
    this._saving.set(true);
    this._error.set(null);

    return this.api.update(id, payload).pipe(
      tap((updated) => this.upsert(updated)),
      catchError((err) => {
        this._error.set('No se pudo actualizar la habitación.');
        return throwError(() => err);
      }),
      finalize(() => this._saving.set(false))
    );
  }

  deleteHabitacion(id: number): Observable<void> {
    this._saving.set(true);
    this._error.set(null);

    return this.api.delete(id).pipe(
      tap(() => {
        const nextMap = new Map(this._habitacionesMap());
        nextMap.delete(id);
        this._habitacionesMap.set(nextMap);
      }),
      catchError((err) => {
        this._error.set('No se pudo eliminar la habitación.');
        return throwError(() => err);
      }),
      finalize(() => this._saving.set(false))
    );
  }

  private upsert(habitacion: Habitacion): void {
    const nextMap = new Map(this._habitacionesMap());
    nextMap.set(habitacion.id, habitacion);
    this._habitacionesMap.set(nextMap);
  }
}