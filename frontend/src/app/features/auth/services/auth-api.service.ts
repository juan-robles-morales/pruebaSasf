import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { AuthService } from '../../../core/services/auth.service';
import { environment } from '../../../../enviroments/enviroments';
import { tap } from 'rxjs/internal/operators/tap';
import { toAuthSession, toUsuario } from '../adapter/auth.adapter';
import { map } from 'rxjs/internal/operators/map';
import { RegisterRequest } from '../models/auth.model';
import { Usuario } from '../../../core/models/usuario.model';
import { Observable } from 'rxjs/internal/Observable';

@Injectable({ providedIn: 'root' })
export class AuthApiService {
    private readonly http = inject(HttpClient);
    private readonly authService = inject(AuthService);
    private readonly apiUrl = `${environment.apiUrl}/auth`;

    login(credentials: { email: string; password: string }) {
        return this.http.post<{ token: string; usuario: any }>(`${this.apiUrl}/login`, credentials)
            .pipe(
                map((res) => toAuthSession(res)),
                tap((session) => this.authService.setSession(session.usuario, session.token))
            );
    }

    register(payLoad: RegisterRequest): Observable<Usuario> {
        return this.http.post<unknown>(`${this.apiUrl}/register`, payLoad).pipe(
            map((res)=> toUsuario(res))
        )
    }
}