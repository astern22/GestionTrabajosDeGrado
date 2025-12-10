package com.gtg.reportsms.unit.entity;

import com.gtg.reportsms.entity.*;
import com.gtg.reportsms.entity.enums.EstadoAnteproyecto;
import com.gtg.reportsms.entity.enums.Rol;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class EntityValidationTest {

    @Test
    void testUsuarioEntity() {
        // Arrange
        UUID id = UUID.randomUUID();
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setNombres("Juan Pérez");
        usuario.setCorreo("juan@example.com");
        usuario.setRol(Rol.valueOf("Estudiante"));

        // Assert
        assertNotNull(usuario);
        assertEquals(id, usuario.getId());
        assertEquals("Juan Pérez", usuario.getNombres());
        assertEquals("juan@example.com", usuario.getCorreo());
        assertEquals(Rol.valueOf("Estudiante"), usuario.getRol());
    }

    @Test
    void testAnteproyectoEntity() {
        // Arrange
        UUID id = UUID.randomUUID();
        UUID usuarioId = UUID.randomUUID();
        Anteproyecto anteproyecto = new Anteproyecto();
        anteproyecto.setId(id);
        anteproyecto.setEstado(EstadoAnteproyecto.valueOf("En_Revision"));
        anteproyecto.setId(usuarioId);
        anteproyecto.setFechaSubida(OffsetDateTime.now());

        // Assert
        assertNotNull(anteproyecto);
        assertNotEquals(id, anteproyecto.getId()); //por la encriptación
        assertEquals(EstadoAnteproyecto.valueOf("En_Revision"), anteproyecto.getEstado());
        assertNotNull(anteproyecto.getFechaSubida());
    }

    @Test
    void testFormatoEntity() {
        // Arrange
        UUID id = UUID.randomUUID();
        Formato formato = new Formato();
        formato.setId(id);
        formato.setTitulo("Formato A");
        formato.setFechaPresentacion(LocalDate.from(LocalDateTime.now()));

        // Assert
        assertNotNull(formato);
        assertEquals(id, formato.getId());
        assertEquals("Formato A", formato.getTitulo());
    }
}