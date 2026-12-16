import { Injectable, signal, computed } from '@angular/core';
import { RolUsuario, Usuario } from '../models/usuario.model';
const USER_KEY = 'auth-user';
const TOKEN_KEY = 'auth-token';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
    private readonly _currentUser = signal<Usuario | null>(this.loadStoredUser());
    private readonly _token = signal<string | null>(localStorage.getItem(TOKEN_KEY));

    readonly currentUser = this._currentUser.asReadonly();
    readonly isAuthenticated = computed(() => this._currentUser() !== null);
    readonly userRole = computed<RolUsuario | null>(() => this._currentUser()?.rolUsuario ?? null);
    readonly isAdmin = computed(() => this.userRole() === 'ADMIN');

    setSession(usuario: Usuario, token: string | null = null): void {
        localStorage.setItem(USER_KEY, JSON.stringify(usuario));
        this._currentUser.set(usuario);
        if(token) {
            localStorage.setItem(TOKEN_KEY, token);
            this._token.set(token);
        }
    }

    clearSession(): void {
        localStorage.removeItem(USER_KEY);
        localStorage.removeItem(TOKEN_KEY);
        this._currentUser.set(null);
        this._token.set(null);
    }

    getToken(): string | null {
        return this._token();
    }

    getDefaultRouteForRole(): string {
        return this.isAdmin() ? '/admin/habitaciones' : '/habitaciones';
    }

    private loadStoredUser(): Usuario | null {
         const raw = localStorage.getItem(USER_KEY);
         if(!raw) return null;
         try {
             return JSON.parse(raw) as Usuario;
         } catch {
             return null;
         }
    }
}