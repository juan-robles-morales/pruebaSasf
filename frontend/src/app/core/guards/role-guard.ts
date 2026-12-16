import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { RolUsuario } from '../models/usuario.model';
import { AuthService } from '../services/auth.service';

export const roleGuard = (allowedRoles: readonly RolUsuario[]): CanActivateFn => {
  return () => {
    const authService = inject(AuthService);
    const router = inject(Router);
    const currentRole = authService.userRole();

    if (currentRole && allowedRoles.includes(currentRole)) {
      return true;
    }

    return router.createUrlTree([authService.getDefaultRouteForRole()]);
  };
};