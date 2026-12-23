import { Component, computed, inject, input, output, signal } from '@angular/core';
import { ConfirmInvitePayload, MemberItem, SentInvitation } from '../../../models/Space';
import { form, required } from '@angular/forms/signals';
import { SpaceService } from '../../../services/space-service';
import { LucideLock } from '@lucide/angular';
import { TextInput } from '../inputs/text-input/text-input';
import { DatePipe } from '@angular/common';

@Component({
  imports: [TextInput, DatePipe],
  selector: 'app-invite-accept',
  styleUrl: './invite-accept.css',
  templateUrl: './invite-accept.html',
})
export class InviteAccept {
  private readonly spaceService = inject(SpaceService);
  invite = input.required<SentInvitation>();
  readonly confirmed = output<MemberItem>();
  readonly cancelled = output<SentInvitation>();

  protected readonly icons = {
    lock: LucideLock,
  };

  confirmPayload = signal<ConfirmInvitePayload>({ code: "" });
  confirmForm = form(this.confirmPayload, (scheme) => {
    required(scheme.code, { message: 'Veuillez renseigner ce champ' });
  })
  confirmInvite = (e: SubmitEvent) => {
    e.preventDefault();
    this.spaceService.confirmInvite(this.invite().to, this.confirmPayload().code)
      .subscribe((user) => {
        this.confirmed.emit(user);
      });
  }
}
