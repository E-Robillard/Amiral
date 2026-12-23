import { Service, inject, signal, computed } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { LoginPayload, LoginResponse, RegisterPayload } from '../models/Auth';
import { tap } from 'rxjs';
import { MeResponse } from '../models/Space';

@Service()
export class AuthService {
    private readonly http = inject(HttpClient);
    private readonly router = inject(Router);

    readonly firstname = signal<string | null>(null);
    private readonly email = signal<string | null>(null);
    readonly token = 
        signal<string | null>(localStorage.getItem('token'));
    readonly isAuthenticated = computed(() => this.token() !== null);

    register(payload: RegisterPayload) {
        return this.http.post<LoginResponse>('/api/register', payload).pipe(
            tap((user: LoginResponse) => {
                localStorage.setItem('token', user.token);
                this.firstname.set(user.firstname);
                this.email.set(user.username)
                this.token.set(user.token);
            }),
        );
    }

    login(payload: LoginPayload) {
        return this.http.post<LoginResponse>('/api/login', payload).pipe(
            tap((user: LoginResponse) => {
                localStorage.setItem('token', user.token);
                this.firstname.set(user.firstname);
                this.email.set(user.username)
                this.token.set(user.token);
            }),
        );
    }

    setFromMe(me: MeResponse) {
        this.email.set(me.email);
        this.firstname.set(me.firstname);
    }

    logout() {
        localStorage.removeItem('token');
        this.firstname.set(null);
        this.email.set(null);
        this.token.set(null);
        this.router.navigate(['/login']);
    }
}
