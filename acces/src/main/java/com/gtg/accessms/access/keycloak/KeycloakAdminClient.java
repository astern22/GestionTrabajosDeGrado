package com.gtg.accessms.access.keycloak;

import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class KeycloakAdminClient {

    private final String realm = "gtg";

    private final Keycloak keycloak = KeycloakBuilder.builder()
            .serverUrl("http://localhost:8180")
            .realm("master")
            .clientId("admin-cli")
            .username("admin")
            .password("admin")
            .build();

    public void crearUsuarioConRol(String correo, String password, String rol) {

        // Crear usuario
        UserRepresentation user = new UserRepresentation();
        user.setEnabled(true);
        user.setUsername(correo);
        user.setEmail(correo);
        user.setEmailVerified(true);

        // Crear usuario en Keycloak
        Response response = keycloak.realm(realm)
                .users()
                .create(user);

        if (response.getStatus() != 201) {
            throw new RuntimeException("Error creando usuario: " + response.getStatus());
        }

        String userId = CreatedResponseUtil.getCreatedId(response);
        log.info("Usuario creado {}", userId);

        // Crear credencial de contraseña correctamente
        CredentialRepresentation cred = new CredentialRepresentation();
        cred.setType(CredentialRepresentation.PASSWORD);
        cred.setTemporary(false);
        cred.setValue(password);

        // <<< ESTA LÍNEA ES CRÍTICA >>>
        keycloak.realm(realm)
                .users()
                .get(userId)
                .resetPassword(cred);

        // Asignar rol
        RoleRepresentation roleRep =
                keycloak.realm(realm).roles().get(rol).toRepresentation();

        keycloak.realm(realm)
                .users()
                .get(userId)
                .roles()
                .realmLevel()
                .add(List.of(roleRep));

        log.info("Rol {} asignado al usuario {}", rol, correo);
    }
}
