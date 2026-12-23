import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth-service';
import { catchError, throwError } from 'rxjs';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  if (!req.url.startsWith('/api/')) return next(req);

  const zone = Intl.DateTimeFormat().resolvedOptions().timeZone;

  const auth = inject(AuthService);
  const reqWithAuth = auth.isAuthenticated()
    ? req.clone({ setHeaders: { Authorization: `Bearer ${auth.token()}`, 'X-Timezone': zone } })
    : req.clone({ setHeaders: { 'X-Timezone': zone } });

  return next(reqWithAuth).pipe(
    catchError((error: unknown) => {
      if (
        error instanceof HttpErrorResponse &&
        error.status === 401 &&
        auth.token() &&
        !req.url.startsWith('/api/auth/')
      ) {
        auth.logout();
        //auth.refresh();
      }
      return throwError(() => error);
    }),
  );
};
