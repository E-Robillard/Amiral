import { Routes } from '@angular/router';
import { auhenticatedGuard, guessGuard,  } from "./guards/auhenticated-guard";

export const routes: Routes = [
    {
        path: 'login',
        canActivate: [guessGuard],
        loadComponent: () => 
            import('./pages/signin/signin').then(m => m.Signin),
    },
    {
        path: '',
        canActivateChild: [auhenticatedGuard],
        children: [
            {
                path: 'dashboard',
                loadComponent: () =>
                import('./pages/dashboard/dashboard').then(m => m.Dashboard)
            },
        ]
    },
];
