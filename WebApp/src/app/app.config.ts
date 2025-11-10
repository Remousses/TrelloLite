import { ApplicationConfig, importProvidersFrom , provideAppInitializer, provideZoneChangeDetection } from '@angular/core';
import { provideRouter, Router } from '@angular/router';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { provideOAuthClient } from 'angular-oauth2-oidc';

import { routes } from './app.routes';
import { LocationStrategy, PathLocationStrategy } from '@angular/common';
import { authInterceptorFn } from './interceptors/auth.interceptor';
import { authInitializerFn } from './configuration/auth.config';

export const appConfig: ApplicationConfig = {
  providers: [
    provideOAuthClient({
      resourceServer: {
        allowedUrls: ['http://localhost:8080/api/v1/trello-lite-app'],
        sendAccessToken: true
      }
    }),
    provideAppInitializer(authInitializerFn()),
    provideRouter(routes),
    provideHttpClient(withInterceptors([authInterceptorFn])),
    importProvidersFrom(BrowserAnimationsModule),
    provideZoneChangeDetection({ eventCoalescing: true }),
    { provide: LocationStrategy, useClass: PathLocationStrategy }
  ]
};