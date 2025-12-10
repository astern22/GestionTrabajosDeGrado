package com.gtg.reportsms.unit.entity;

import com.gtg.reportsms.entity.Usuario;
import com.gtg.reportsms.entity.enums.Programa;
import com.gtg.reportsms.entity.enums.Rol;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SimpleUsuarioTest {

    @Test
    void testUsuarioCreation() {
        // Arrange
        UUID id = UUID.randomUUID();
        Usuario usuario = new Usuario();

        // Act
        usuario.setId(id);
        usuario.setNombres("Juan Pérez");
        usuario.setApellidos("González");
        usuario.setCorreo("juan@example.com");
        usuario.setCelular("123456789");
        usuario.setPrograma(Programa.IngenieriaDeSistemas);
        usuario.setContrasenia("password123");
        usuario.setRol(Rol.Estudiante);

        // Assert
        assertEquals(id, usuario.getId());
        assertEquals("Juan Pérez", usuario.getNombres());
        assertEquals("González", usuario.getApellidos());
        assertEquals("juan@example.com", usuario.getCorreo());
        assertEquals("123456789", usuario.getCelular());
        assertEquals(Programa.IngenieriaDeSistemas, usuario.getPrograma());
        assertEquals("password123", usuario.getContrasenia());
        assertEquals(Rol.Estudiante, usuario.getRol());
    }

    @Test
    void testUsuarioRoleEnum() {
        Usuario usuario = new Usuario();

        usuario.setRol(Rol.Estudiante);
        assertEquals(Rol.Estudiante, usuario.getRol());

        usuario.setRol(Rol.Coordinador);
        assertEquals(Rol.Coordinador, usuario.getRol());

        usuario.setRol(Rol.JefeDepartamento);
        assertEquals(Rol.JefeDepartamento, usuario.getRol());
    }

    @Test
    void testUsuarioEquality() {
        UUID id = UUID.randomUUID();

        Usuario usuario1 = new Usuario();
        usuario1.setId(id);
        usuario1.setNombres("User 1");
        usuario1.setCorreo("user1@example.com");

        Usuario usuario2 = new Usuario();
        usuario2.setId(id); // Same ID
        usuario2.setNombres("User 2");
        usuario2.setCorreo("user2@example.com");

        // Different objects, same ID
        assertNotSame(usuario1, usuario2);
        assertEquals(usuario1.getId(), usuario2.getId());
    }
}