import { CurrencyPipe } from '@angular/common';
import { Component, DestroyRef, OnInit, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { EstadoHabitacion, Habitacion } from '../../models/habitacion.model';
import { HabitacionesStateService } from '../../services/habitaciones-state.service';

@Component({
  selector: 'app-admin-habitaciones-page',
  imports: [ReactiveFormsModule, CurrencyPipe],
  templateUrl: './admin-habitaciones-page.html'
})
export class AdminHabitacionesPage implements OnInit {
  private readonly state = inject(HabitacionesStateService);
  private readonly fb = inject(NonNullableFormBuilder);
  private readonly destroyRef = inject(DestroyRef);

  readonly habitaciones = this.state.habitaciones;
  readonly loading = this.state.loading;
  readonly saving = this.state.saving;
  readonly error = this.state.error;

  readonly showForm = signal(false);
  readonly editingHabitacion = signal<Habitacion | null>(null);
  readonly estados: readonly EstadoHabitacion[] = ['DISPONIBLE', 'MANTENIMIENTO'];

  readonly form = this.fb.group({
    numero: [101, [Validators.required, Validators.min(1)]],
    cantidad: [2, [Validators.required, Validators.min(1)]],
    tarifa: [0, [Validators.required, Validators.min(0)]],
    estadoHabitacion: ['DISPONIBLE' as EstadoHabitacion, [Validators.required]],
  });

  ngOnInit(): void {
    this.state.loadHabitaciones();
  }

  openCreateForm(): void {
    this.editingHabitacion.set(null);
    this.form.reset({
      numero: 101,
      cantidad: 2,
      tarifa: 0,
      estadoHabitacion: 'DISPONIBLE',
    });
    this.showForm.set(true);
  }

  openEditForm(hab: Habitacion): void {
    this.editingHabitacion.set(hab);
    this.form.patchValue({
      numero: hab.numero,
      cantidad: hab.cantidad,
      tarifa: hab.tarifa,
      estadoHabitacion: hab.estadoHabitacion,
    });
    this.showForm.set(true);
  }

  closeForm(): void {
    this.showForm.set(false);
    this.editingHabitacion.set(null);
  }

  onSubmit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const payload = this.form.getRawValue();
    const editing = this.editingHabitacion();

    const request$ = editing
      ? this.state.updateHabitacion(editing.id, payload)
      : this.state.createHabitacion(payload);

    request$.pipe(takeUntilDestroyed(this.destroyRef)).subscribe({
      next: () => this.closeForm(),
      error: () => {
        // El mensaje ya queda en HabitacionesStateService.error()
      },
    });
  }

  onDelete(id: number): void {
    this.state
      .deleteHabitacion(id)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe();
  }
}