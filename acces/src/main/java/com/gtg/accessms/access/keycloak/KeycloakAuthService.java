package com.gtg.accessms.access.keycloak;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Slf4j
@Service
public class KeycloakAuthService {

    private static final String KEYCLOAK_URL = "http://localhost:8180/realms/gtg/protocol/openid-connect/token";

    public Map<String, Object> authenticate(String username, String password) {

        WebClient client = WebClient.create();

        return client.post()
                .uri(KEYCLOAK_URL)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .bodyValue(
                        "grant_type=password&client_id=gtg-desktop&username="
                                + username + "&password=" + password
                )
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }
}
