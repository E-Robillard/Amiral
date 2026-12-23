import { Component, input, model } from '@angular/core';
import { Field, FormField } from '@angular/forms/signals';
import { LucideDynamicIcon, LucideIcon } from '@lucide/angular';

@Component({
  imports: [LucideDynamicIcon, FormField],
  selector: 'app-time-input',
  styleUrl: './time-input.css',
  templateUrl: './time-input.html',
})
export class TimeInput {
  readonly value = model('');
  label = input.required<string>();
  field = input.required<Field<string | null, string>>();
  
  readonly min = input<string>();
  readonly max = input<string>();

  placeholder = input<string>();
  complement = input<string>();
  icon = input<LucideIcon>();

  errors = input<string[]>([]);
}
