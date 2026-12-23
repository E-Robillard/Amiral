import { Component } from '@angular/core';
import { Calendar } from '../../components/calendar/calendar';

@Component({
  imports: [Calendar],
  selector: 'app-dashboard',
  styleUrl: './dashboard.css',
  templateUrl: './dashboard.html',
})
export class Dashboard {}
