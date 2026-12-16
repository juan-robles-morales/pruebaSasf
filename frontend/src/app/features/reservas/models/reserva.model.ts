export type EstadoReserva = 'CONFIRMADA' | 'CANCELADA' | 'COMPLETADA';

export type MetodoPago = 'EFECTIVO' | 'TARJETA' ;

export interface Reserva {
  readonly id: number;
  readonly usuarioId: number;
  readonly usuarioNombre: string;
  readonly habitacionId: number;
  readonly habitacionNumero: number;
  readonly capacidad: number;
  readonly fechaEntrada: string; // 'YYYY-MM-DD'
  readonly fechaSalida: string;  // 'YYYY-MM-DD'
  readonly estado: EstadoReserva;
  readonly precioTotal: number;
}

export interface ReservaRequest {
  readonly usuarioId: number;
  readonly habitacionId: number;
  readonly fechaEntrada: string;
  readonly fechaSalida: string;
  readonly metodoPago: MetodoPago;
}