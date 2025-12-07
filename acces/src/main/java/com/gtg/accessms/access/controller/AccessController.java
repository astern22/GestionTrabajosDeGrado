package com.gtg.accessms.access.controller;

import com.gtg.accessms.access.dto.RegisterRequest;
import com.gtg.accessms.access.keycloak.KeycloakAuthService;
import com.gtg.accessms.access.repository.IAccessRepository;
import com.gtg.accessms.access.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/access")
public class AccessController {

    @Autowired
    private KeycloakAuthService keycloakAuthService;

    @Autowired
    private IAccessRepository accessRepository;

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registrarUsuario(@RequestBody RegisterRequest request) {
        try {
            String mensaje = authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(mensaje);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error en el registro: " + e.getMessage());
        }
    }

    @PostMapping("/token")
    public ResponseEntity<?> obtenerToken(@RequestBody Map<String, String> request) {
        try {
            var token = keycloakAuthService.authenticate(
                    request.get("correo"),
                    request.get("contrasenia")
            );
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Credenciales inválidas"));
        }
    }

    // 🟢 Ahora obtiene el correo desde el Gateway (HEADER)
    @PostMapping("/user_info")
    public ResponseEntity<?> obtenerInfoUsuario(HttpServletRequest request) {
        try {
            String correo = request.getHeader("X-User-Email");

            if (correo == null || correo.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("error", "No se recibió el correo del usuario desde el gateway"));
            }

            var usuarioOpt = accessRepository.findByCorreo(correo);

            if (usuarioOpt.isPresent()) {
                var usuario = usuarioOpt.get();

                var userInfo = Map.of(
                        "id", usuario.getId(),
                        "nombres", usuario.getNombres(),
                        "apellidos", usuario.getApellidos(),
                        "correo", usuario.getCorreo(),
                        "rol", usuario.getRol(),
                        "programa", usuario.getPrograma()
                );

                return ResponseEntity.ok(userInfo);
            }

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Usuario no encontrado"));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error en ACCESS: " + e.getMessage()));
        }
    }

}
