import { inject } from "@angular/core";
import { Router } from "@angular/router";
import { OAuthService } from "angular-oauth2-oidc";

export const authConfig = {
  issuer: 'http://localhost:8081/realms/trello-lite',
  redirectUri: window.location.origin + '/index.html',
  clientId: 'trello-lite-frontend',
  responseType: 'code',
  scope: 'openid profile email', // + any api scope if defined
  showDebugInformation: true,
  requireHttps: false, // only dev
  // PKCE is used by default with responseType 'code'
};

// Initialize to load the Discovery document and manage the login
export const authInitializerFn = () => {
  return () => {
    const oauthService = inject(OAuthService);
    const router = inject(Router);

    return new Promise<void>((resolve, reject) => {
        oauthService.configure(authConfig);

        // Load the discovery document and then attempt login if already redirected
        oauthService.loadDiscoveryDocumentAndTryLogin().then(() => {
        if (!oauthService.hasValidAccessToken()) {
            // If no valid token is provided, initiate the code flow.
            oauthService.initCodeFlow(window.location.pathname);
        } else {
            // Valid token available
            resolve();
            // Redirects to the saved or root state
            if (oauthService.state) {
              const uri = decodeURIComponent(oauthService.state);
              router.navigateByUrl(uri);
            } else {
              router.navigateByUrl('/');
            }
        }
        }).catch(err => reject(err));
    });
  };
};