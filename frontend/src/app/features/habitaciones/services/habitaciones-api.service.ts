import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable, map } from 'rxjs';
import { environment } from '../../../../enviroments/enviroments';
import { toHabitacion, toHabitacionList } from '../adapters/habitacion.adapter';
import { Habitacion, HabitacionRequest } from '../models/habitacion.model';

@Injectable({ providedIn: 'root' })
export class HabitacionesApiService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = `${environment.apiUrl}/habitaciones`;

  getAll(): Observable<Habitacion[]> {
    return this.http.get<unknown>(this.baseUrl).pipe(map((res) => toHabitacionList(res)));
  }

  getById(id: number): Observable<Habitacion> {
    return this.http.get<unknown>(`${this.baseUrl}/${id}`).pipe(map((res) => toHabitacion(res)));
  }

  create(payload: HabitacionRequest): Observable<Habitacion> {
    return this.http.post<unknown>(this.baseUrl, payload).pipe(map((res) => toHabitacion(res)));
  }

  update(id: number, payload: HabitacionRequest): Observable<Habitacion> {
    return this.http
      .put<unknown>(`${this.baseUrl}/${id}`, payload)
      .pipe(map((res) => toHabitacion(res)));
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}