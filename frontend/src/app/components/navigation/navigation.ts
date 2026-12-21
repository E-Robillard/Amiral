import { Component, inject, signal } from '@angular/core';
import { LucideMenu, LucideX } from '@lucide/angular';
import { AuthService } from '../../services/auth-service';
import { MeService } from '../../services/space-service';

@Component({
  imports: [LucideMenu, LucideX],
  selector: 'app-navigation',
  styleUrl: './navigation.css',
  templateUrl: './navigation.html',
})
export class Navigation {
  open = signal(false);

  toggle() { this.open.update(v => !v); }
  close()  { this.open.set(false); }
}
