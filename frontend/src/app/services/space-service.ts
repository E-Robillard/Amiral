import { HttpClient } from '@angular/common/http';
import { inject, Service, signal } from '@angular/core';
import { SpaceItemResponse, MeResponse, NewSpacePayload, NewSpaceResponse, MemberItem, InviteResponse, SentInvitation } from '../models/Space';
import { map, Observable, tap } from 'rxjs';
import { AuthService } from './auth-service';

@Service()
export class SpaceService {
    private readonly http = inject(HttpClient);
    private readonly authService = inject(AuthService);

    readonly spaces = signal<SpaceItemResponse[]>([]);
    readonly selectedId = 
        signal<number | null>(parseInt(localStorage.getItem('space') + '') 
        ?? null);
    readonly invite = signal<InviteResponse[]>([]);
    

    me() {
        return this.http.get<MeResponse>('/api/me').pipe(
            tap((me: MeResponse) => {
                this.spaces.set(me.spaces);
                if (!this.selectedId() && me.spaces.length > 0)
                    this.selectedId.set(me.spaces[0].id);
                this.invite.set(me.invites);
                this.authService.setFromMe(me);
            })
        );
    }

    create(payload: NewSpacePayload) {
        return this.http.post<NewSpaceResponse>('/api/space', payload).pipe(
            tap((space: NewSpaceResponse) => {
                this.spaces.update((old) => [...old, space]);
                this.select(space.id);
            })
        );
    }

    select(id: number) {
        localStorage.setItem('space', id + "");
        this.selectedId.set(id);
    }

    sendInvite(email: string) {
        return this.http.post<void>('/api/space/' + this.selectedId() + '/invite?email=' + email, {})
    }

    confirmInvite(email: string, code: string): Observable<MemberItem> {
        return this.http.post<MemberItem>('/api/space/' + this.selectedId() + '/invite?email=' + email + '&code=' + code, {})
    }

    getPendingInvite(): Observable<SentInvitation[]> {
        return this.http.get<SentInvitation[]>('/api/me/invite/pending')
            .pipe(map((invites) => invites.filter((inv) => inv.space.id == this.selectedId())))
    }
}
