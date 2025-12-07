package com.gtg.api_gateway.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Component
public class JwtAuthenticationFilter implements WebFilter {

    @Value("${jwt.public-key}")
    private String publicKeyPem;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // ======================================================
        // 🔓 RUTAS COMPLETAMENTE PÚBLICAS
        // ======================================================
        if (path.equals("/api/access/token") ||
                path.equals("/api/access/register") ||
                path.startsWith("/processes/") ||
                path.startsWith("/reportes/")) {

            // System.out.println("🟡 Ruta pública permitida: " + path);
            return chain.filter(exchange);
        }

        // ======================================================
        // 🔐 SOLO PROTEGER /api/access/**
        // ======================================================
        if (path.startsWith("/api/access/")) {

            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                System.out.println("⛔ No se proporcionó token");
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            String token = authHeader.substring(7);

            try {
                PublicKey publicKey = getPublicKey();

                Claims claims = Jwts.parserBuilder()
                        .setSigningKey(publicKey)
                        .build()
                        .parseClaimsJws(token)
                        .getBody();

                String email = claims.get("preferred_username", String.class);

                System.out.println("🟢 TOKEN VALIDADO CORRECTAMENTE");
                System.out.println("📧 Correo del usuario: " + email);
                System.out.println("Issuer: " + claims.getIssuer());
                System.out.println("Roles: " + claims.get("realm_access"));

                // Agregar el correo al header
                ServerWebExchange mutatedExchange = exchange.mutate()
                        .request(builder -> builder.headers(h -> h.set("X-User-Email", email)))
                        .build();

                return chain.filter(mutatedExchange);

            } catch (Exception e) {
                System.out.println("⛔ ERROR VALIDANDO TOKEN: " + e.getMessage());
                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                return exchange.getResponse().setComplete();
            }
        }

        // ======================================================
        // 🔓 CUALQUIER OTRA RUTA ES PÚBLICA
        // ======================================================
        return chain.filter(exchange);
    }

    private PublicKey getPublicKey() throws Exception {
        String publicKeyClean = publicKeyPem
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s+", "");

        byte[] decoded = Base64.getDecoder().decode(publicKeyClean);

        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePublic(keySpec);
    }
}
