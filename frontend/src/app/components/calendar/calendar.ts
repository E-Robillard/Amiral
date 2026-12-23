import { Component, effect, inject, Signal, signal, viewChild } from '@angular/core';
import { DatePipe } from '@angular/common';
import { CalendarService } from '../../services/calendar-service';
import { CalendarEvent, CreateEventForm } from '../../models/Calendar';
import { SpaceService } from '../../services/space-service';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { Subscription } from 'rxjs';
import { CalendarEventCard } from '../calendar-event-card/calendar-event-card';
import { Dialog } from '../dialog/dialog';
import { TextInput } from '../forms/inputs/text-input/text-input';
import { DateInput } from '../forms/inputs/date-input/date-input';
import { LucideCalendar, LucideClockArrowRight, LucideRepeat, LucideTag, LucideTimer } from '@lucide/angular';
import { form, required, validate, min } from '@angular/forms/signals';
import { TimeInput } from '../forms/inputs/time-input/time-input';
import { Select, SelectOption } from '../forms/inputs/select/select';
import { NumericInput } from '../forms/inputs/numeric-input/numeric-input';
import { toIsoDate, toIsoTime, toUTC } from '../../utils/date';

@Component({
  imports: [CalendarEventCard, Dialog, TextInput, DateInput, TimeInput, Select, NumericInput, DatePipe],
  selector: 'app-calendar',
  styleUrl: './calendar.css',
  templateUrl: './calendar.html',
})
export class Calendar {
  private readonly spaceService = inject(SpaceService);
  private readonly calendarService = inject(CalendarService);

  private readonly untilDestroyed = takeUntilDestroyed<Map<Date, CalendarEvent[]>>();
  private sub?: Subscription;

  readonly loading = signal<boolean>(true);
  readonly data = signal<Map<Date,CalendarEvent[]>>(new Map());
  readonly popupNewOpen = signal<boolean>(false);

  readonly icons = {
    calendar: LucideCalendar,
    interval: LucideClockArrowRight,
    repeat: LucideRepeat,
    tag: LucideTag,
    time: LucideTimer,
  }
  
  constructor() {
    effect(() => {
      if (this.spaceService.selectedId()) this.load();
    });
  }

  private load() {
    this.sub?.unsubscribe();
    this.loading.set(true);
    this.data.set(new Map());
    this.sub = this.calendarService.get().pipe(this.untilDestroyed).subscribe((events) => {
      this.loading.set(false);
      this.data.set(events);
    });
  }

  private readonly dialog: Signal<Dialog> = viewChild.required<Dialog>('dlg');
  open() { this.dialog().open(); }
  close() { this.dialog().close(); }

  protected readonly repeats: readonly SelectOption[] = [
    { value: 'DAY',   label: 'Tous les ... jours' },
    { value: 'WEEK',  label: 'Toutes les ... semaines' },
    { value: 'MONTH', label: 'Tous les ... mois' },
    { value: 'YEAR', label: 'Tous les ... ans' },
  ];

  initialValues: CreateEventForm = {
    name: '',
    private: false,
    fromDate: new Date(),
    fromTime: null,
    toDate: new Date(),
    toTime: null,
    repeat: null,
    unit: '',
    interval: 1,
  }
  newEventPayload = signal<CreateEventForm>(this.initialValues);
  newEventForm = form(this.newEventPayload, (scheme) => {
    required(scheme.name, { message: 'Veuillez renseigner ce champ' });
    required(scheme.fromDate, { message: 'Veuillez renseigner ce champ' });
    required(scheme.toDate, { message: 'Veuillez renseigner ce champ' });
    required(scheme.interval, { message: 'Veuillez renseigner ce champ' });
    
    required(scheme.fromTime, {
      message: 'Veuillez renseigner ce champ',
      when: ({ valueOf }) => valueOf(scheme.toTime) !== null,
    });

    validate(scheme.toTime, ({ value, valueOf }) => {
      const fromDate = valueOf(scheme.fromDate);
      const toDate = valueOf(scheme.toDate);
      const fromTime = valueOf(scheme.fromTime);
      const toTime = value();

      if (!fromDate || !toDate || !fromTime || !toTime)
        return null;

      if (fromDate.getTime() == toDate.getTime() && fromTime >= toTime) {
        return {
          kind: 'invalidTimeRange',
          message: "L'heure de fin doit être après l'heure de début.",
        };
      }

      return null;
    });

    min(scheme.interval, 1, { message: 'Minimum 1' });
  })
  protected save(e: Event) {
    e.preventDefault();
    const p: CreateEventForm = this.newEventPayload();
    const from = p.fromTime ? toUTC(toIsoDate(p.fromDate), toIsoTime(new Date(p.fromTime))!) : { date: toIsoDate(p.fromDate), time: null };
    const to = p.toTime ? toUTC(toIsoDate(p.toDate), toIsoTime(new Date(p.toTime))!) : { date: toIsoDate(p.toDate), time: null };
    this.calendarService.create({
      name: p.name,
      private: p.private,
      fromDate: from.date,
      fromTime: from.time,
      toDate: to.date,
      toTime: to.time,
      repeat: p.unit ? { unit: p.unit, interval: p.interval } : null,
    })
      .subscribe(() => {
        this.reset();
        this.load();
      });
  }
  toIso(d: Date) {return toIsoDate(d)};

  protected setAllDay(e: Event) {
    const checked = (e.target as HTMLInputElement).checked;
    this.newEventForm.fromTime().value.set(checked ? null : '9:00');
    if (checked) this.newEventForm.toTime().value.set(null);
  }
  protected setNoEnd(e: Event) {
    const checked = (e.target as HTMLInputElement).checked;
    this.newEventForm.toTime().value.set(checked ? null : '17:00');
  }

  protected reset() {
    this.newEventPayload.set(this.initialValues);
    this.close();
  }
}
