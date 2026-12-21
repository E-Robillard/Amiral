import { Component, input, model } from '@angular/core';

export interface SliderOption<T = string> {
  readonly value: T;
  readonly label: string;
  readonly disabled?: boolean;
}

@Component({
  imports: [],
  selector: 'app-horizontal-slider',
  styleUrl: './horizontal-slider.css',
  templateUrl: './horizontal-slider.html',
})
export class HorizontalSlider {
  options = input.required<SliderOption[]>();
  selected = model.required<SliderOption>();

  change(value : any): void {
    const option = this.options().find((opt) => opt.value == value);
    if (option) this.selected.set(option);
  }
}
