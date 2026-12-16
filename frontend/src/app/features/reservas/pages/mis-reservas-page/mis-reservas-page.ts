import { CurrencyPipe } from '@angular/common';
import { Component, DestroyRef, OnInit, computed, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import {
  AbstractControl,
  NonNullableFormBuilder,
  ReactiveFormsModule,
  ValidationErrors,
  Validators,
} from '@angular/forms';
import { AuthService } from '../../../../core/services/auth.service';
import { MetodoPago, Reserva } from '../../models/reserva.model';
import { ReservasStateService } from '../../services/reservas-state.service';

function rangoFechasValidator(group: AbstractControl): ValidationErrors | null {
  const entrada = group.get('fechaEntrada')?.value as string | undefined;
  const salida = group.get('fechaSalida')?.value as string | undefined;
  if (!entrada || !salida) return null;
  return salida > entrada ? null : { rangoInvalido: true };
}

@Component({
  selector: 'app-mis-reservas-page',
  imports: [ReactiveFormsModule, CurrencyPipe],
  templateUrl: './mis-reservas-page.html',
})
export class MisReservasPageComponent implements OnInit {
  private readonly reservasState = inject(ReservasStateService);
  private readonly authService = inject(AuthService);
  private readonly fb = inject(NonNullableFormBuilder);
  private readonly destroyRef = inject(DestroyRef);

  readonly loading = this.reservasState.loading;
  readonly saving = this.reservasState.saving;
  readonly error = this.reservasState.error;
  readonly isAdmin = this.authService.isAdmin;

  readonly reservasVisibles = computed(() =>
    this.isAdmin() ? this.reservasState.reservas() : this.reservasState.misReservas()
  );

  readonly showForm = signal(false);
  readonly editingReserva = signal<Reserva | null>(null);
  readonly metodosPago: readonly MetodoPago[] = ['EFECTIVO', 'TARJETA'];

  readonly form = this.fb.group(
    {
      habitacionId: [1, [Validators.required, Validators.min(1)]],
      fechaEntrada: ['', [Validators.required]],
      fechaSalida: ['', [Validators.required]],
      metodoPago: ['TARJETA' as MetodoPago, [Validators.required]],
    },
    { validators: rangoFechasValidator }
  );

  ngOnInit(): void {
    this.reservasState.loadReservas();
  }

  openCreateForm(): void {
    this.editingReserva.set(null);
    this.form.reset({
      habitacionId: 1,
      fechaEntrada: '',
      fechaSalida: '',
      metodoPago: 'TARJETA',
    });
    this.showForm.set(true);
  }

  openEditForm(reserva: Reserva): void {
    this.editingReserva.set(reserva);
    this.form.patchValue({
      habitacionId: reserva.habitacionId,
      fechaEntrada: reserva.fechaEntrada,
      fechaSalida: reserva.fechaSalida,
    });
    this.showForm.set(true);
  }

  closeForm(): void {
    this.showForm.set(false);
    this.editingReserva.set(null);
  }

  onSubmit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const usuarioId = this.editingReserva()?.usuarioId ?? this.authService.currentUser()?.id;
    if (!usuarioId) return;

    const payload = {
      usuarioId,
      ...this.form.getRawValue(),
    };

    const editing = this.editingReserva();
    const request$ = editing
      ? this.reservasState.updateReserva(editing.id, payload)
      : this.reservasState.createReserva(payload);

    request$.pipe(takeUntilDestroyed(this.destroyRef)).subscribe({
      next: () => this.closeForm(),
      error: () => {
        // El mensaje de error ya queda expuesto en ReservasStateService.error()
      },
    });
  }

  onCancelar(id: number): void {
    this.reservasState
      .cancelarReserva(id)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe();
  }
}