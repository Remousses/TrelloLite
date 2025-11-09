import { inject, Injectable } from '@angular/core';
import { CanActivate, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Injectable({ providedIn: 'root' })
export class AuthGuard implements CanActivate {
  private readonly auth = inject(AuthService);

  constructor() {}

  canActivate(): boolean {
    if (this.auth.isLoggedIn) return true;
    
    this.auth.login(); // redirect to Keycloak login
    return false;
  }
}