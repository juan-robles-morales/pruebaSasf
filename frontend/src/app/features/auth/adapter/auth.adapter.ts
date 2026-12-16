import {RolUsuario, Usuario} from '../../../core/models/usuario.model';
import{ AuthSession } from '../models/auth.model';

function isRecord(value: unknown): value is Record<string, unknown> {
  return typeof value === 'object' && value !== null;
}

function parseRol(value: unknown): RolUsuario {
  if (typeof value !== 'string') {
    throw new Error(`Rol de usuario inválido: ${String(value)}`);
  }

  const normalized = value.trim().toUpperCase().replace(/^ROLE?_/, '');

  if (normalized === 'HUESPED' || normalized === 'ADMIN') {
    return normalized;
  }

  throw new Error(`Rol de usuario inválido: ${value}`);
}

export function toUsuario(raw: unknown): Usuario {
  if(!isRecord(raw)) throw new Error('Respuesta invalida de autenticacion desde el servidor');

  return {
    id: Number(raw['id']?? 0),
    nombre: String(raw['nombre']?? ''),
    email: String(raw['email']?? ''),
    rolUsuario: parseRol(raw['rol'] ?? raw['rolUsuario'])
  }
}

export function toAuthSession(raw: unknown): AuthSession {
  if(!isRecord(raw)) throw new Error('Respuesta invalida de autenticacion desde el servidor');  
  
  const token = typeof raw['token'] === 'string' ? raw['token'] : null;
  const userPayload = isRecord(raw['usuario']) ? raw['usuario'] : null;

  return {
    token,
    usuario: toUsuario(userPayload)
  }
}
