import { Component, input, model } from '@angular/core';
import { Field, FormField } from '@angular/forms/signals';
import { LucideCalendar, LucideDynamicIcon, LucideIcon } from '@lucide/angular';

@Component({
  imports: [LucideDynamicIcon, FormField],
  selector: 'app-date-input',
  styleUrl: './date-input.css',
  templateUrl: './date-input.html',
})
export class DateInput {
  readonly value = model('');
  label = input.required<string>();
  field = input.required<Field<Date | null, string>>();
  
  readonly min = input<string>();
  readonly max = input<string>();

  placeholder = input<string>();
  complement = input<string>();
  icon = input<LucideIcon>();

  errors = input<string[]>([]);
}
