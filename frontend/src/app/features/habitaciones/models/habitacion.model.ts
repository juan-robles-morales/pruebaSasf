export type EstadoHabitacion = 'DISPONIBLE' | 'MANTENIMIENTO';

export interface Habitacion {
  readonly id: number;
  readonly numero: number;
  readonly cantidad: number;
  readonly tarifa: number;
  readonly estadoHabitacion: EstadoHabitacion;
}

export interface HabitacionRequest {
  readonly numero: number;
  readonly cantidad: number;
  readonly tarifa: number;
  readonly estadoHabitacion: EstadoHabitacion;
}