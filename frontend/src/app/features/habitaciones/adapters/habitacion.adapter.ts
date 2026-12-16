import { EstadoHabitacion, Habitacion } from '../models/habitacion.model';

function isRecord(value: unknown): value is Record<string, unknown> {
  return typeof value === 'object' && value !== null;
}

function parseEstado(value: unknown): EstadoHabitacion {
  return value === 'MANTENIMIENTO' ? 'MANTENIMIENTO' : 'DISPONIBLE';
}

export function toHabitacion(raw: unknown): Habitacion {
  if (!isRecord(raw)) {
    throw new Error('Respuesta de habitación inválida desde el servidor.');
  }

  return {
    id: Number(raw['id'] ?? 0),
    numero: Number(raw['numero'] ?? 0),
    cantidad: Number(raw['cantidad'] ?? 0),
    tarifa: Number(raw['tarifa'] ?? 0),
    estadoHabitacion: parseEstado(raw['estadoHabitacion']),
  };
}

export function toHabitacionList(raw: unknown): Habitacion[] {
  if (!Array.isArray(raw)) return [];
  return raw.map((item) => toHabitacion(item));
}