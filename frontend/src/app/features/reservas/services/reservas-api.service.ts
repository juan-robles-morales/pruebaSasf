import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';
import { environment } from '../../../../enviroments/enviroments';
import { toReserva, toReservaList } from '../adapters/reserva.adapter';
import { Reserva, ReservaRequest } from '../models/reserva.model';

@Injectable({ providedIn: 'root' })
export class ReservasApiService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = `${environment.apiUrl}/reservas`;

  getAll(): Observable<Reserva[]> {
    return this.http.get<unknown>(this.baseUrl).pipe(map((res) => toReservaList(res)));
  }

  getById(id: number): Observable<Reserva> {
    return this.http.get<unknown>(`${this.baseUrl}/${id}`).pipe(map((res) => toReserva(res)));
  }

  create(payload: ReservaRequest): Observable<Reserva> {
    return this.http.post<unknown>(this.baseUrl, payload).pipe(map((res) => toReserva(res)));
  }

  update(id: number, payload: ReservaRequest): Observable<Reserva> {
    return this.http.put<unknown>(`${this.baseUrl}/${id}`, payload).pipe(map((res) => toReserva(res)));
  }

  cancelar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}