export type RolUsuario = 'HUESPED' | 'ADMIN'; 
export interface Usuario {
  readonly id: number;
  readonly nombre: string;
  readonly email: string;
  readonly rolUsuario: RolUsuario;
}
