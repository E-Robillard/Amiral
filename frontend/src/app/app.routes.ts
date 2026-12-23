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
            {
                path: 'new-home',
                loadComponent: () =>
                import('./pages/new-space/new-space').then(m => m.NewSpace)
            },
            {
                path: 'invite',
                loadComponent: () =>
                import('./pages/invite/invite').then(m => m.Invite)
            },
        ]
    },
];
