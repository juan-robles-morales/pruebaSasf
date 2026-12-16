import { Usuario } from '../../../core/models/usuario.model';

export interface LoginRequest {
  readonly email: string;
  readonly password: string;
}

export interface RegisterRequest {
  readonly nombre: string;
  readonly email: string;
  readonly password: string;
}

export interface AuthSession {
  readonly token: string | null;
  readonly usuario: Usuario;
}