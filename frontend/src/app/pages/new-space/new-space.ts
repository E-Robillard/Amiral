import { Component, inject, signal } from '@angular/core';
import { LucideTag } from '@lucide/angular';
import { SpaceService } from '../../services/space-service';
import { form, required } from '@angular/forms/signals';
import { NewSpacePayload } from '../../models/Space';
import { TextInput } from '../../components/forms/inputs/text-input/text-input';
import { Router } from '@angular/router';

@Component({
  imports: [TextInput],
  selector: 'app-new-space',
  styleUrl: './new-space.css',
  templateUrl: './new-space.html',
})
export class NewSpace {
  private readonly spaceService = inject(SpaceService);
  private readonly router = inject(Router);

  protected readonly icons = {
    tag: LucideTag,
  };

  createPayload = signal<NewSpacePayload>({ name: "" });
  createForm = form(this.createPayload, (scheme) => {
    required(scheme.name, { message: 'Veuillez renseigner ce champ' });
  })
  create = (e: SubmitEvent) => {
    e.preventDefault();
    this.spaceService.create(this.createPayload())
      .subscribe(() => {
        this.router.navigateByUrl("/invite")
      });
  }
}
