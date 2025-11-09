package com.remousses.trello_lite.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KeycloakAdminService {

    private final RestTemplate rest = new RestTemplate();
    @Value("${keycloak.url}")
    private String keycloakUrl;
    @Value("${keycloak.realm}")
    private String realm;
    @Value("${spring.security.oauth2.client.registration.keycloak-admin.client-id}")
    private String clientId;
    @Value("${spring.security.oauth2.client.registration.keycloak-admin.client-secret}")
    private String clientSecret;

    private String obtainAdminAccessToken() {
        var tokenUrl = String.format("%s/realms/%s/protocol/openid-connect/token", keycloakUrl, realm);
        var params = new LinkedMultiValueMap<String, String>();
        params.add("grant_type", "client_credentials");
        params.add("client_id", clientId);
        params.add("client_secret", clientSecret);

        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        var resp = rest.postForEntity(tokenUrl, new HttpEntity<>(params, headers), Map.class);
        var body = resp.getBody();
        if (body == null || !body.containsKey("access_token")) {
            throw new IllegalStateException("Unable to obtain admin token from Keycloak");
        }
        return (String) body.get("access_token");
    }

    public void createUser(String username, String email, String password) {
        var token = obtainAdminAccessToken();
        var createUrl = String.format("%s/admin/realms/%s/users", keycloakUrl, realm);

        var user = Map.of(
                "username", username,
                "email", email,
                "enabled", true,
                "credentials", List.of(Map.of("type", "password", "value", password, "temporary", false))
        );

        var headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        rest.postForEntity(createUrl, new HttpEntity<>(user, headers), Void.class);
    }
}