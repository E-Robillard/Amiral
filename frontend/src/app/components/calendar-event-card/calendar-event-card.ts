import { Component, computed, input } from '@angular/core';
import { CalendarEvent } from '../../models/Calendar';

@Component({
  imports: [],
  selector: 'app-calendar-event-card',
  styleUrl: './calendar-event-card.css',
  templateUrl: './calendar-event-card.html',
})
export class CalendarEventCard {
  readonly event = input.required<CalendarEvent>();
  readonly day = input.required<String>();

  protected readonly start = computed(() => this.event().fromTime?.slice(0, 5) ?? null);
  protected readonly end = computed(() => this.event().toTime?.slice(0, 5) ?? null);

  protected readonly time = computed(() => {
    const { fromDate, toDate, fromTime, toTime } = this.event();
    const from = fromTime?.slice(0, 5);
    const to = toTime?.slice(0, 5);

    if (fromDate === toDate) return to ? [from, to] : [from];
    if (this.day() === fromDate) return from ? [`À partir de ${from}`] : [];
    if (this.day() === toDate) return to ? [`Fin à ${to}`] : [];
    return ['Toute la journée'];
  });
}
