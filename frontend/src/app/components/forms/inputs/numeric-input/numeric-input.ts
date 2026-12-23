import { Component, input } from '@angular/core';
import { Field, FormField } from '@angular/forms/signals';
import { LucideDynamicIcon, LucideIcon } from '@lucide/angular';

@Component({
  imports: [LucideDynamicIcon, FormField],
  selector: 'app-numeric-input',
  styleUrl: './numeric-input.css',
  templateUrl: './numeric-input.html',
})
export class NumericInput {
  label = input.required<string>();
  field = input.required<Field<number, string>>();

  type = input<'text' | 'email' | 'password'>('text');
  complement = input<string>();
  icon = input<LucideIcon>();

  errors = input<string[]>([]);
}
