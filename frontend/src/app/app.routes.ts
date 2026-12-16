import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guards';
import { guestGuard } from './core/guards/guest.guard';
import { roleGuard } from './core/guards/role.guard';
import { MainLayout } from './layout/main-layout/main-layout';

export const routes: Routes = [
  {
    path: 'auth',
    canActivate: [guestGuard],
    loadChildren: () => import('./features/auth/auth.routes').then((m) => m.AUTH_ROUTES),
  },
  {
    path: '',
    component: MainLayout,
    canActivate: [authGuard],
    children: [
      { path: '', redirectTo: 'habitaciones', pathMatch: 'full' },
      {
        path: 'habitaciones',
        loadChildren: () =>
          import('./features/habitaciones/habitaciones.routes').then((m) => m.HABITACIONES_ROUTES),
      },
      {
        path: 'admin/habitaciones',
        canActivate: [roleGuard(['ADMIN'])],
        loadChildren: () =>
          import('./features/habitaciones/habitaciones.routes').then(
            (m) => m.ADMIN_HABITACIONES_ROUTES
          ),
      },
      {
        path: 'mis-reservas',
        loadChildren: () =>
          import('./features/reservas/reservas.routes').then((m) => m.RESERVAS_ROUTES),
      },
    ],
  },
  { path: '**', redirectTo: 'auth/login' },
];