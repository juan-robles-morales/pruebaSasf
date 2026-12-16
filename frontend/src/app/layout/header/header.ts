import { Component, inject } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-header',
  imports: [RouterLink, RouterLinkActive],
  template: `
    <header class="navbar">
      <a routerLink="/" class="brand">HotelApp</a>

      <nav>
        <a routerLink="/habitaciones" routerLinkActive="active">Habitaciones</a>

        @if (!authService.isAdmin()) {
          <a routerLink="/mis-reservas" routerLinkActive="active">Mis Reservas</a>
        }

        @if (authService.isAdmin()) {
          <a routerLink="/admin/habitaciones" routerLinkActive="active">Administrar</a>
        }
      </nav>

      <div class="user-menu">
        @if (authService.currentUser(); as user) {
          <span>{{ user.nombre }} ({{ user.rolUsuario }})</span>
          <button type="button" (click)="logout()">Salir</button>
        }
      </div>
    </header>
  `,
})
export class Header {
  protected readonly authService = inject(AuthService);
  private readonly router = inject(Router);

  logout(): void {
    this.authService.clearSession();
    void this.router.navigate(['/auth/login']);
  }
}