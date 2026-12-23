import { Component, inject, signal } from '@angular/core';
import { LucideMenu, LucideX } from '@lucide/angular';
import { AuthService } from '../../services/auth-service';
import { SpaceService } from '../../services/space-service';
import { filter, fromEvent, merge } from 'rxjs';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { HomeSlider } from '../forms/inputs/home-slider/home-slider';
import { UserCard } from '../user-card/user-card';

@Component({
  imports: [LucideMenu, LucideX, HomeSlider, UserCard, RouterLink],
  selector: 'app-navigation',
  styleUrl: './navigation.css',
  templateUrl: './navigation.html',
})
export class Navigation {
  private readonly spaceService: SpaceService = inject(SpaceService);
  private readonly router: Router = inject(Router);
  open = signal(false);

  constructor() {
    merge(
      this.router.events.pipe(filter(e => e instanceof NavigationEnd)),
      fromEvent(document, 'visibilitychange').pipe(filter(() => !document.hidden)),
    )
      .pipe(takeUntilDestroyed())
      .subscribe(() => this.spaceService.me().subscribe());
  }

  toggle() { this.open.update(v => !v); }
  close()  { this.open.set(false); }
}
