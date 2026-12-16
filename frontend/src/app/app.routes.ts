import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guards';
import { MainLayout } from './layout/main-layout/main-layout';
import { guestGuard } from './core/guards/guest.guard';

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
      { path: '', redirectTo: 'mis-reservas', pathMatch: 'full' },
      {
        path: 'mis-reservas',
        loadChildren: () =>
          import('./features/reservas/reservas.routes').then((m) => m.RESERVAS_ROUTES),
      }, 
    ],
  },
  { path: '**', redirectTo: 'auth/login' },
];