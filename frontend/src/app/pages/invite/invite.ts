import { Component, inject, signal } from '@angular/core';
import { MemberItem, SendInvitePayload, SentInvitation } from '../../models/Space';
import { SpaceService } from '../../services/space-service';
import { LucideMail } from '@lucide/angular';
import { form, required } from '@angular/forms/signals';
import { TextInput } from '../../components/forms/inputs/text-input/text-input';
import { InviteAccept } from '../../components/forms/invite-accept/invite-accept';

@Component({
  imports: [TextInput, InviteAccept],
  selector: 'app-invite',
  styleUrl: './invite.css',
  templateUrl: './invite.html',
})
export class Invite {
  private readonly spaceService = inject(SpaceService);
  pending = signal<SentInvitation[]>([]);
  members = signal<MemberItem[]>([]);

  protected readonly icons = {
    mail: LucideMail,
  };

  constructor() {
    this.spaceService.getPendingInvite().subscribe((invites) => {
      this.pending.set(invites)});
  }

  invitePayload = signal<SendInvitePayload>({ email: "" });
  inviteForm = form(this.invitePayload, (scheme) => {
    required(scheme.email, { message: 'Veuillez renseigner ce champ' });
  })
  sendInvite = (e: SubmitEvent) => {
    e.preventDefault();
    this.spaceService.sendInvite(this.invitePayload().email)
      .subscribe(() => {
        this.pending.update((old) => [...old, {
          space: this.spaceService.spaces().find((s) => s.id == this.spaceService.selectedId())!,
          to: this.invitePayload().email,
          expires_at: new Date(Date.now() + 10 * 60 * 1000).toISOString(),
        }])
      });
  }

  confirmed = (user: MemberItem) => {
    this.members.update((old) => [...old, user]);
    this.pending.update((old) => old.filter((inv) => inv.to != user.email));
  }
}
