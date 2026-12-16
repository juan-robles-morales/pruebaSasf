import { EstadoReserva, Reserva } from '../models/reserva.model';

function isRecord(value: unknown): value is Record<string, unknown> {
  return typeof value === 'object' && value !== null;
}

function parseEstado(value: unknown): EstadoReserva {
  if (
    value === 'COMPLETADA' ||
    value === 'CONFIRMADA' ||
    value === 'CANCELADA' 
  ) {
    return value;
  }
  return 'CONFIRMADA';
}

export function toReserva(raw: unknown): Reserva {
  if (!isRecord(raw)) {
    throw new Error('Respuesta de reserva inválida desde el servidor.');
  }

  return {
    id: Number(raw['id'] ?? 0),
    usuarioId: Number(raw['usuarioId'] ?? 0),
    usuarioNombre: String(raw['usuarioNombre'] ?? ''),
    habitacionId: Number(raw['habitacionId'] ?? 0),
    habitacionNumero: Number(raw['habitacionNumero'] ?? 0),
    capacidad: Number(raw['capacidad'] ?? 0),
    fechaEntrada: String(raw['fechaEntrada'] ?? ''),
    fechaSalida: String(raw['fechaSalida'] ?? ''),
    estado: parseEstado(raw['estado']),
    precioTotal: Number(raw['precioTotal'] ?? 0),
  };
}

export function toReservaList(raw: unknown): Reserva[] {
  if (!Array.isArray(raw)) return [];
  return raw.map((item) => toReserva(item));
}