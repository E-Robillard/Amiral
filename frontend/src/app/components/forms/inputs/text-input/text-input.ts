import { Component, input } from '@angular/core';
import { Field, FormField } from '@angular/forms/signals';
import { LucideDynamicIcon, LucideIcon } from '@lucide/angular';

@Component({
  imports: [LucideDynamicIcon, FormField],
  selector: 'app-text-input',
  styleUrl: './text-input.css',
  templateUrl: './text-input.html',
})
export class TextInput {
  label = input.required<string>();
  field = input.required<Field<string, string>>();

  type = input<'text' | 'email' | 'password'>('text');
  placeholder = input<string>();
  complement = input<string>();
  icon = input<LucideIcon>();

  errors = input<string[]>([]);
}
