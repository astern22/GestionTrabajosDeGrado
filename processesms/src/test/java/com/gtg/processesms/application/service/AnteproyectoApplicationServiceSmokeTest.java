package com.gtg.processesms.application.service;

import com.gtg.processesms.application.dto.AnteproyectoResponseDTO;
import com.gtg.processesms.application.dto.AnteproyectoSubmitDTO;
import com.gtg.processesms.application.dto.AsignarEvaluadoresSubmitDTO;
import com.gtg.processesms.application.dto.AsignarEvaluadoresResponseDTO;
import com.gtg.processesms.domain.exception.NotFoundException;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.AnteproyectoAggregate;
import com.gtg.processesms.domain.model.FormatoAggregate;
import com.gtg.processesms.domain.model.enums.EstadoAnteproyecto;
import com.gtg.processesms.domain.port.out.AnteproyectoRepositoryPort;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import com.gtg.processesms.domain.port.out.NotificacionPort;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios (mockeados) para AnteproyectoApplicationService.
 *
 * Nota: este test no modifica código productivo. Usa Mockito para crear DTOs/usuarios simulados.
 */
@ExtendWith(MockitoExtension.class)
class AnteproyectoApplicationServiceTest {

    @Mock
    private AnteproyectoRepositoryPort anteproyectoRepository;

    @Mock
    private FormatoRepositoryPort formatoRepository;

    @Mock
    private UsuarioRepositoryPort usuarioRepository;

    @Mock
    private NotificacionPort notificacionPort;

    @InjectMocks
    private AnteproyectoApplicationService service;

    @Test
    @DisplayName("submitAnteproyecto - flujo feliz: guarda y notifica")
    void submitAnteproyecto_success() {
        // ids
        UUID formatoId = UUID.randomUUID();
        UUID docenteId = UUID.randomUUID();
        UUID jefeId = UUID.randomUUID();

        // DTO mock (no dependemos de constructor concreto)
        AnteproyectoSubmitDTO dto = mock(AnteproyectoSubmitDTO.class);
        when(dto.getFormatoId()).thenReturn(formatoId);
        when(dto.getDocenteId()).thenReturn(docenteId);
        when(dto.getArchivoPath()).thenReturn("/tmp/archivo.pdf");

        // Formato aggregate (domain model, tiene builder en el proyecto)
        FormatoAggregate formatoAgg = FormatoAggregate.builder()
                .formatoId(formatoId)
                .titulo("Título de prueba")
                .build();

        // Usuario docente (infrastructure entity) - mock
        Usuario docente = mock(Usuario.class);
        when(docente.getId()).thenReturn(docenteId);
        when(docente.getCorreo()).thenReturn("docente@uni.edu");

        // Jefe de departamento (en la lista retornada por usuarioRepository.findAll())
        Usuario jefe = mock(Usuario.class);
        when(jefe.getId()).thenReturn(jefeId);
        when(jefe.getCorreo()).thenReturn("jefe@uni.edu");
        // su rol se compara por name() en el servicio; devolvemos enum-like con name() "JefeDepartamento"
        // Como Usuario es una clase de la infra, hacemos que getRol() devuelva un enum simulado con name()
        Object rolJefe = new Object() {
            @Override
            public String toString() { return "JefeDepartamento"; }
            public String name() { return "JefeDepartamento"; }
        };


        // Prepare repository mocks
        when(formatoRepository.findById(formatoId)).thenReturn(Optional.of(formatoAgg));
        when(anteproyectoRepository.existsByFormatoId(formatoId)).thenReturn(false);
        when(usuarioRepository.findById(docenteId)).thenReturn(Optional.of(docente));
        when(usuarioRepository.findAll()).thenReturn(Arrays.asList(jefe));

        // Simular el guardado: crear aggregate que simula la entidad guardada (con id y fecha)
        AnteproyectoAggregate saved = AnteproyectoAggregate.builder()
                .id(UUID.randomUUID())
                .formatoId(formatoId)
                .docenteId(docenteId)
                .archivoPath(dto.getArchivoPath())
                .estado(EstadoAnteproyecto.En_Revision)
                .fechaSubida(OffsetDateTime.now())
                .jefeDepartamentoId(jefeId)
                .evaluadoresIds(Collections.emptyList())
                .build();

        when(anteproyectoRepository.save(any(AnteproyectoAggregate.class))).thenReturn(saved);

        // Act
        AnteproyectoResponseDTO response = service.submitAnteproyecto(dto);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(saved.getId());
        assertThat(response.getFormatoId()).isEqualTo(formatoId);
        assertThat(response.getDocenteId()).isEqualTo(docenteId);
        assertThat(response.getArchivoPath()).isEqualTo("/tmp/archivo.pdf");
        assertThat(response.getEstado()).isEqualTo(saved.getEstado().name());
        verify(notificacionPort, times(1)).enviarEvento(any());

        // verify repositories consulted
        verify(formatoRepository).findById(formatoId);
        verify(anteproyectoRepository).existsByFormatoId(formatoId);
        verify(usuarioRepository).findById(docenteId);
        verify(usuarioRepository).findAll();
        verify(anteproyectoRepository).save(any(AnteproyectoAggregate.class));
    }

    @Test
    @DisplayName("submitAnteproyecto - formato no encontrado -> NotFoundException")
    void submitAnteproyecto_formatoNotFound_throws() {
        UUID formatoId = UUID.randomUUID();
        AnteproyectoSubmitDTO dto = mock(AnteproyectoSubmitDTO.class);
        when(dto.getFormatoId()).thenReturn(formatoId);

        when(formatoRepository.findById(formatoId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.submitAnteproyecto(dto))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Formato no encontrado");

        verify(formatoRepository).findById(formatoId);
        verifyNoMoreInteractions(anteproyectoRepository, usuarioRepository, notificacionPort);
    }

    // Nota: si quieres tests para asignarEvaluadores podemos agregar dos casos similares:
    // - flujo feliz (usuarios encontrados, evaluadores válidos)
    // - errores (anteproyecto no encontrado, validaciones que arrojan ValidationException)
    // Puedo añadirlos si los quieres.

}
