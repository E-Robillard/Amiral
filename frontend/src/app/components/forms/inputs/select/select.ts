import { booleanAttribute, Component, input } from '@angular/core';
import { Field, FormField } from '@angular/forms/signals';
import { LucideChevronDown, LucideDynamicIcon, LucideIcon } from '@lucide/angular';

export interface SelectOption {
  readonly value: string;
  readonly label: string;
  readonly disabled?: boolean;
}

@Component({
  imports: [LucideDynamicIcon, LucideChevronDown, FormField],
  selector: 'app-select',
  styleUrl: './select.css',
  templateUrl: './select.html',
})
export class Select {
  label = input.required<string>();
  field = input.required<Field<string, string>>();
  options = input.required<readonly SelectOption[]>();

  nullable = input(false, { transform: booleanAttribute });
  placeholder = input<string>('Choisir…');
  complement = input<string>();
  icon = input<LucideIcon>();
  errors = input<string[]>([]);
}