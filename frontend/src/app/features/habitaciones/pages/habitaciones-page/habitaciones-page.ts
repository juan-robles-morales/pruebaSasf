import { CurrencyPipe } from '@angular/common';
import { Component, OnInit, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { HabitacionesStateService } from '../../services/habitaciones-state.service';

@Component({
  selector: 'app-habitaciones-page',
  imports: [CurrencyPipe, RouterLink],
  template: `
    <section class="habitaciones-page">
      <header class="page-header">
        <h1>Habitaciones Disponibles</h1>
        <a routerLink="/mis-reservas">Ir a Mis Reservas</a>
      </header>

      @if (error(); as errorMsg) {
        <p role="alert">{{ errorMsg }}</p>
      }

      @if (loading()) {
        <p>Cargando habitaciones...</p>
      } @else if (disponibles().length === 0) {
        <p>No hay habitaciones disponibles en este momento.</p>
      } @else {
        <div class="habitaciones-grid">
          @for (hab of disponibles(); track hab.id) {
            <article class="habitacion-card">
              <h2>Habitación #{{ hab.numero }}</h2>
              <p>Capacidad: {{ hab.cantidad }} persona(s)</p>
              <p>Tarifa por noche: <strong>{{ hab.tarifa | currency }}</strong></p>
              <p>Estado: {{ hab.estadoHabitacion }}</p>
              <a routerLink="/mis-reservas">Reservar (ID: {{ hab.id }})</a>
            </article>
          }
        </div>
      }
    </section>
  `,
})
export class HabitacionesPage implements OnInit {
  private readonly state = inject(HabitacionesStateService);

  readonly disponibles = this.state.disponibles;
  readonly loading = this.state.loading;
  readonly error = this.state.error;

  ngOnInit(): void {
    this.state.loadHabitaciones();
  }
}