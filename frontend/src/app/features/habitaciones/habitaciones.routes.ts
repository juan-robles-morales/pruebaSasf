import { Routes } from '@angular/router';

export const HABITACIONES_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./pages/habitaciones-page/habitaciones-page').then((m) => m.HabitacionesPage),
  },
];

export const ADMIN_HABITACIONES_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./pages/admin-habitaciones-page/admin-habitaciones-page').then(
        (m) => m.AdminHabitacionesPage
      ),
  },
];