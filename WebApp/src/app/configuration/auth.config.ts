import { inject } from "@angular/core";
import { Router } from "@angular/router";
import { OAuthService } from "angular-oauth2-oidc";
import { Observable } from "rxjs";

export const authConfig = {
  issuer: 'http://localhost:8081/realms/trello-lite',
  redirectUri: window.location.origin + '/index.html',
  clientId: 'trello-lite-frontend',
  responseType: 'code',
  scope: 'openid profile email', // + any api scope if defined
  showDebugInformation: true,
  requireHttps: false, // seulement dev
  // PKCE is used by default with responseType 'code'
};

export const authInitalizerFn = () => {

return () => {
    const oauthService = inject(OAuthService);
    const router = inject(Router)
    oauthService.configure(authConfig);
    return new Promise((resolve, reject) => {
        initialize(oauthService).subscribe((loggedIn: any) => {
            if (!loggedIn) {
                reject('could not login the user');
                return;
            }
            resolve(true);
            if (oauthService.state) {
                const uri = decodeURIComponent(oauthService.state);
                router.navigateByUrl(uri);
            } else {
                router.navigateByUrl('/');
            }
        })
    });
  };
}

function initialize(_oauthService: OAuthService): Observable<boolean> {
   return new Observable<boolean>((observer) => {

    _oauthService.loadDiscoveryDocumentAndTryLogin().then(_ => {
        if (!_oauthService.hasValidIdToken() || !_oauthService.hasValidAccessToken()) {
            const path = window.location.pathname;
            _oauthService.initCodeFlow(path);
        } else {
            observer.next(true);
            observer.complete();
        }
    });
  });
}