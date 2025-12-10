package com.gtg.accessms.access;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gtg.accessms.access.dto.RegisterRequest;
import com.gtg.accessms.access.entity.Programa;
import com.gtg.accessms.access.entity.Rol;
import com.gtg.accessms.access.entity.Usuario;
import com.gtg.accessms.access.keycloak.KeycloakAuthService;
import com.gtg.accessms.access.repository.IAccessRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AccessApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @MockitoBean
    private IAccessRepository accessRepository;

    @MockitoBean
    private KeycloakAuthService keycloakAuthService;

    @Test
    void contextLoads() {
    }

    @Test
    @DisplayName("POST /api/access/register devuelve 400 si el correo ya está registrado")
    void testRegistroFallidoPorCorreoDuplicado() throws Exception {

        RegisterRequest req = new RegisterRequest();
        req.setNombres("Juan");
        req.setApellidos("Pérez");
        req.setCelular("3000000000");
        req.setCorreo("prueba@unicauca.edu.co");
        req.setContrasenia("Abc123!");
        req.setRol(Rol.values()[0]);
        req.setPrograma(Programa.values()[0]);

        Mockito.when(accessRepository.existsByCorreo(anyString()))
                .thenReturn(true);

        mockMvc.perform(post("/api/access/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Error en el registro")));
    }

    @Test
    @DisplayName("POST /api/access/token devuelve 401 si las credenciales son inválidas")
    void testTokenInvalido() throws Exception {

        Mockito.when(keycloakAuthService.authenticate(anyString(), anyString()))
                .thenThrow(new RuntimeException("Credenciales inválidas"));

        Map<String, String> body = Map.of(
                "correo", "usuario@unicauca.edu.co",
                "contrasenia", "mala123"
        );

        mockMvc.perform(post("/api/access/token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(body)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Credenciales inválidas"));
    }

    @Test
    @DisplayName("POST /api/access/user_info devuelve 200 si el usuario existe")
    void testUserInfoOk() throws Exception {

        String correo = "user@unicauca.edu.co";

        Usuario u = Usuario.builder()
                .id(UUID.randomUUID())
                .nombres("Ana")
                .apellidos("García")
                .correo(correo)
                .rol(Rol.values()[0])
                .programa(Programa.values()[0])
                .build();

        Mockito.when(accessRepository.findByCorreo(correo))
                .thenReturn(Optional.of(u));

        mockMvc.perform(post("/api/access/user_info")
                        .header("X-User-Email", correo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.correo").value(correo));
    }

    @Test
    @DisplayName("POST /api/access/user_info devuelve 404 si el usuario no existe")
    void testUserInfoNotFound() throws Exception {

        Mockito.when(accessRepository.findByCorreo(anyString()))
                .thenReturn(Optional.empty());

        mockMvc.perform(post("/api/access/user_info")
                        .header("X-User-Email", "noexiste@unicauca.edu.co"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Usuario no encontrado"));
    }

}
