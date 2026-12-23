import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { SpaceService } from './space-service';
import { CalendarEvent, CreateEventPayload } from '../models/Calendar';
import { map, Observable } from 'rxjs';
import { toIsoDate } from '../utils/date';

@Service()
export class CalendarService {
    private readonly http = inject(HttpClient);
    private readonly spaceService = inject(SpaceService);

    private toLocaleDate = (key: string) => new Date(`${key}T00:00`);

    get(date = new Date(), limit = 7): Observable<Map<Date, CalendarEvent[]>> {

        const maxDate = new Date(date);
        maxDate.setDate(maxDate.getDate() + limit);

        return this.http.get<CalendarEvent[]>('/api/space/' + this.spaceService.selectedId() + '/calendar?from=' + toIsoDate(date) + "&limit=" + limit).pipe(
            map(events => {
                const byDay = new Map<number, CalendarEvent[]>();

                for (const event of events) {

                    const start = new Date(Math.max(new Date(event.fromDate).getTime(), date.getTime()));
                    const end = new Date(Math.min(new Date(event.toDate).getTime(), maxDate.getTime()));

                    for (
                        const key = new Date(start); key.getTime() <= end.getTime(); key.setDate(key.getDate() + 1)
                    ) {
                        byDay.set(key.getTime(), [...(byDay.get(key.getTime()) ?? []), event]);
                    }

                    console.log({
    from: event.fromDate,
    to: event.toDate,
    localizedTo: this.toLocaleDate(event.toDate),
    date,
    maxDate
});
                }

                return new Map([...byDay.entries()].filter((e) => e[1].length > 0).sort(([a], [b]) => a - b).map(([key, val]) => [new Date(key), val]));
            })
        );
    }

    create(payload: CreateEventPayload) {
        return this.http.post<void>('/api/space/' + this.spaceService.selectedId() + '/calendar', payload);
    }
}
