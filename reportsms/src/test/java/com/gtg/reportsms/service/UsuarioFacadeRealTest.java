package com.gtg.reportsms.service;

import com.gtg.reportsms.dto.UsuarioReporteDTO;
import com.gtg.reportsms.entity.Usuario;
import com.gtg.reportsms.entity.enums.Programa;
import com.gtg.reportsms.entity.enums.Rol;
import com.gtg.reportsms.repository.AnteproyectoRepository;
import com.gtg.reportsms.repository.UsuarioRepository;
import com.gtg.reportsms.service.builder.UsuarioReporteBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioFacadeRealTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private UsuarioReporteBuilder builder;

    @Mock
    private AnteproyectoRepository anteproyectoRepository;

    @InjectMocks
    private UsuarioFacade usuarioFacade;

    private Usuario docente1;
    private Usuario docente2;

    @BeforeEach
    void setUp() {
        docente1 = Usuario.builder()
                .id(UUID.randomUUID())
                .nombres("Dr. Carlos Méndez")
                .apellidos("Méndez")
                .correo("carlos@university.edu")
                .rol(Rol.Docente)
                .programa(Programa.IngenieriaDeSistemas)
                .build();

        docente2 = Usuario.builder()
                .id(UUID.randomUUID())
                .nombres("Dra. Laura Pérez")
                .apellidos("Pérez")
                .correo("laura@university.edu")
                .rol(Rol.Docente)
                .programa(Programa.IngenieriaDeSistemas)
                .build();
    }

    @Test
    void whenRepositoryReturnsOneDocente_thenFacadeReturnsOneDto() {
        // Arrange
        when(usuarioRepository.findByRolAndPrograma(Rol.Docente, Programa.IngenieriaDeSistemas))
                .thenReturn(List.of(docente1));

        UsuarioReporteDTO dto = UsuarioReporteDTO.builder()
                .id(docente1.getId())
                .nombres(docente1.getNombres())
                .apellidos(docente1.getApellidos())
                .correo(docente1.getCorreo())
                .rol(docente1.getRol())
                .programa(docente1.getPrograma())
                .build();

        when(builder.build(docente1)).thenReturn(dto);

        // Act
        List<UsuarioReporteDTO> result = usuarioFacade.obtenerDocentesIngenieriaDeSistemasDTO();

        // Assert
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCorreo()).isEqualTo(docente1.getCorreo());
        verify(usuarioRepository).findByRolAndPrograma(Rol.Docente, Programa.IngenieriaDeSistemas);
        verify(builder).build(docente1);
        verifyNoMoreInteractions(usuarioRepository, builder, anteproyectoRepository);
    }

    @Test
    void whenRepositoryReturnsMultipleDocentes_thenFacadeMapsAllToDtos() {
        // Arrange
        when(usuarioRepository.findByRolAndPrograma(Rol.Docente, Programa.IngenieriaDeSistemas))
                .thenReturn(List.of(docente1, docente2));

        UsuarioReporteDTO dto1 = UsuarioReporteDTO.builder()
                .id(docente1.getId())
                .nombres(docente1.getNombres())
                .apellidos(docente1.getApellidos())
                .correo(docente1.getCorreo())
                .rol(docente1.getRol())
                .programa(docente1.getPrograma())
                .build();

        UsuarioReporteDTO dto2 = UsuarioReporteDTO.builder()
                .id(docente2.getId())
                .nombres(docente2.getNombres())
                .apellidos(docente2.getApellidos())
                .correo(docente2.getCorreo())
                .rol(docente2.getRol())
                .programa(docente2.getPrograma())
                .build();

        when(builder.build(docente1)).thenReturn(dto1);
        when(builder.build(docente2)).thenReturn(dto2);

        // Act
        List<UsuarioReporteDTO> result = usuarioFacade.obtenerDocentesIngenieriaDeSistemasDTO();

        // Assert
        assertThat(result).isNotNull();
        assertThat(result).hasSize(2);
        assertThat(result).extracting("correo")
                .containsExactlyInAnyOrder(docente1.getCorreo(), docente2.getCorreo());

        verify(usuarioRepository).findByRolAndPrograma(Rol.Docente, Programa.IngenieriaDeSistemas);
        verify(builder).build(docente1);
        verify(builder).build(docente2);
        verifyNoMoreInteractions(usuarioRepository, builder, anteproyectoRepository);
    }
}
