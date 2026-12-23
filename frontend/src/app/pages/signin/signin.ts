import { Component, inject, signal } from '@angular/core';
import { HorizontalSlider, SliderOption } from '../../components/forms/inputs/horizontal-slider/horizontal-slider';
import { TextInput } from '../../components/forms/inputs/text-input/text-input';
import { LucideCalendar, LucideLock, LucideMail, LucideUser } from '@lucide/angular';
import { LoginPayload, LoginResponse, RegisterPayload } from '../../models/Auth';
import { email, form, required } from '@angular/forms/signals';
import { AuthService } from '../../services/auth-service';
import { DateInput } from '../../components/forms/inputs/date-input/date-input';
import { toIsoDate } from '../../utils/date';
import { Router } from '@angular/router';
import { SpaceService } from '../../services/space-service';

type RegisterPayloadWithConfirm = RegisterPayload & {confirm: string};

@Component({
  imports: [HorizontalSlider, TextInput, DateInput],
  selector: 'app-signin',
  styleUrl: './signin.css',
  templateUrl: './signin.html',
})
export class Signin {
  private readonly authService: AuthService = inject(AuthService);
  private readonly spaceService: SpaceService = inject(SpaceService);
  private readonly router: Router = inject(Router);

  sliderOptions: SliderOption[] = [
    { value: 'SIGNIN', label: 'Se connecter' },
    { value: 'REGISTER',  label: 'Nouveau compte' },
  ];
  sliderValue = signal<SliderOption>(this.sliderOptions[0]);

  protected readonly icons = { 
    calendar: LucideCalendar,
    mail: LucideMail, 
    user: LucideUser, 
    lock: LucideLock };

  loginPayload = signal<LoginPayload>({
    email: '',
    password: '',
  });
  loginForm = form(this.loginPayload, (scheme) => {
    required(scheme.email, { message: 'Veuillez renseigner ce champ' });
    email(scheme.email, { message: 'Veuillez renseigner un adresse email valide' });

    required(scheme.password, { message: 'Veuillez renseigner ce champ' });
  });
  login = (e: SubmitEvent) => {
    e.preventDefault();
    this.authService.login(this.loginPayload())
      .subscribe((loginResponse: LoginResponse) => {
        this.spaceService.me().subscribe();
        this.router.navigateByUrl("/dashboard");
      });
  }

  today = toIsoDate(new Date());
  registerPayload = signal<RegisterPayloadWithConfirm>({
    email: '',
    password: '',
    confirm: '',
    firstname: '',
    birthdate: new Date(Date.UTC(2000, 0, 1)),
  });
  registerForm = form(this.registerPayload, (scheme) => {
    required(scheme.email, { message: 'Veuillez renseigner ce champ' });
    email(scheme.email, { message: 'Veuillez renseigner un adresse email valide' });

    required(scheme.password, { message: 'Veuillez renseigner ce champ' });
    required(scheme.confirm, { message: 'Veuillez renseigner ce champ' });

    required(scheme.firstname, { message: 'Veuillez renseigner ce champ' });
  })
  register = (e: SubmitEvent) => {
    e.preventDefault();
    this.authService.register(this.registerPayload())
      .subscribe((loginResponse: LoginResponse) => {
        this.router.navigateByUrl("/dashboard")
      });
  }
}
