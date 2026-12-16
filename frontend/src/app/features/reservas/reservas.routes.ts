import { Routes } from '@angular/router';

export const RESERVAS_ROUTES: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./pages/mis-reservas-page/mis-reservas-page').then((m) => m.MisReservasPageComponent),
  },
];