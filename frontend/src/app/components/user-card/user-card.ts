import { Component, computed, ElementRef, inject, signal, Signal } from '@angular/core';
import { AuthService } from '../../services/auth-service';
import { SpaceService } from '../../services/space-service';
import { LucideSettings } from '@lucide/angular';

@Component({
  imports: [LucideSettings],
  selector: 'app-user-card',
  styleUrl: './user-card.css',
  templateUrl: './user-card.html',
    host: {
    '(document:click)': 'onDocumentClick($event)',
    '(keydown.escape)': 'settingsOpen.set(false)',
  },
})
export class UserCard {
  private readonly authService = inject(AuthService);
  private readonly spaceService = inject(SpaceService);
  private readonly host = inject<ElementRef<HTMLElement>>(ElementRef);

  firstname: Signal<string | null> = this.authService.firstname;
  space_number: Signal<number> = computed(() => this.spaceService.spaces().length);
  settingsOpen = signal<boolean>(false);

  protected onDocumentClick(event: MouseEvent) {
    if (!this.host.nativeElement.contains(event.target as Node)) this.settingsOpen.set(false);
  }

  logout() {
    this.authService.logout();
  }
}
