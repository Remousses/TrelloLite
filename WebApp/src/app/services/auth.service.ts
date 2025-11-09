import { inject, Injectable } from '@angular/core';
import { OAuthService, AuthConfig } from 'angular-oauth2-oidc';
import { authConfig } from '../configuration/auth.config';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly oauthService = inject(OAuthService);

  constructor() {
    this.configure();
  }

  private configure() {
    this.oauthService.configure(authConfig as AuthConfig);
    this.oauthService.loadDiscoveryDocumentAndTryLogin().then(() => {
      if (!this.oauthService.hasValidAccessToken()) {
        // optionally start silent refresh or redirect to login
      }
    });
    // enable automatic token refresh if you want (via iframe or refresh_token policy)
  }

  login() {
    this.oauthService.initLoginFlow();
  }

  logout() {
    this.oauthService.logOut();
  }

  getAccessToken(): string | null {
    return this.oauthService.getAccessToken();
  }

  get isLoggedIn(): boolean {
    return this.oauthService.hasValidAccessToken();
  }

  getUserProfile() {
    return this.oauthService.loadUserProfile(); // renvoie un Promise<any>
  }
}