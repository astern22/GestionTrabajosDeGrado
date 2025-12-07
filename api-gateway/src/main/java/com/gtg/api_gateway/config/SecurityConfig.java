package com.gtg.api_gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@EnableWebFluxSecurity
@Configuration
public class SecurityConfig {

    @Value("${jwt.public-key}")
    private String publicKeyPem;

    // ✅ Bean obligatorio para validar tokens RS256 de Keycloak
    @Bean
    public ReactiveJwtDecoder jwtDecoder() throws Exception {
        String clean = publicKeyPem
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s+", "");

        byte[] decoded = Base64.getDecoder().decode(clean);

        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decoded);
        PublicKey publicKey = KeyFactory.getInstance("RSA").generatePublic(keySpec);

        return NimbusReactiveJwtDecoder.withPublicKey((RSAPublicKey) publicKey).build();
    }

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchange -> exchange

                        // 🟡 Rutas públicas
                        .pathMatchers("/api/access/token", "/api/access/register")
                        .permitAll()

                        // 🟢 Rutas protegidas por roles
                        .pathMatchers("/reportes/**").authenticated()
                        .pathMatchers("/processes/**").authenticated()
                        .pathMatchers("/api/access/user_info").authenticated()

                        // cualquier otra ruta requiere token válido
                        .anyExchange().authenticated()
                )


                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt -> {

                        })
                )
                .build();
    }
}
