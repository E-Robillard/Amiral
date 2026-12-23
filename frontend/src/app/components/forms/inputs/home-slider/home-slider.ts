import { Component, ElementRef, inject, signal } from '@angular/core';
import { SpaceService } from '../../../../services/space-service';
import { LucideHouse } from '@lucide/angular';
import { RouterLink } from '@angular/router';

@Component({
  imports: [LucideHouse, RouterLink],
  selector: 'app-home-slider',
  styleUrl: './home-slider.css',
  templateUrl: './home-slider.html',
  host: {
    '(document:click)': 'onDocumentClick($event)',
    '(keydown.escape)': 'open.set(false)',
  },
})
export class HomeSlider {
  protected readonly me = inject(SpaceService);
  private readonly host = inject<ElementRef<HTMLElement>>(ElementRef);

  protected readonly open = signal(false);

  protected choose(id: number) {
    this.me.select(id);
    this.open.set(false);
  }

  protected onDocumentClick(event: MouseEvent) {
    if (!this.host.nativeElement.contains(event.target as Node)) this.open.set(false);
  }
}
