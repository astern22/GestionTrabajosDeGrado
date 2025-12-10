package com.gtg.reportsms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gtg.reportsms.dto.FormatoReporteDTO;
import com.gtg.reportsms.service.FormatoFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


/**
 * Tests para FormatoController.
 * - Solo la capa web (WebMvcTest).
 * - Mockea FormatoFacade.
 */
@ExtendWith(SpringExtension.class)
@WebMvcTest(controllers = FormatoController.class)
class FormatoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FormatoFacade formatoFacade;

    @Autowired
    private ObjectMapper objectMapper;

    private FormatoReporteDTO sampleDto;

    @BeforeEach
    void setUp() {
        // Creamos un DTO simple. Asumimos que la clase existe en el proyecto (como en tu controller).
        sampleDto = new FormatoReporteDTO();
        // No es necesario setear todos los campos para estos tests; se verifica estructura JSON/size.
    }

    @Test
    void obtenerTodosFormatos_returnsOkAndList() throws Exception {
        when(formatoFacade.obtenerTodosFormatos()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/reportes/formatos")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)));

        verify(formatoFacade, times(1)).obtenerTodosFormatos();
        verifyNoMoreInteractions(formatoFacade);
    }

    @Test
    void obtenerFormatosPorUsuario_returnsOkAndList() throws Exception {
        UUID usuarioId = UUID.randomUUID();
        when(formatoFacade.obtenerFormatosPorUsuario(usuarioId)).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/reportes/formatos/{usuarioId}", usuarioId)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        verify(formatoFacade, times(1)).obtenerFormatosPorUsuario(usuarioId);
        verifyNoMoreInteractions(formatoFacade);
    }

    @Test
    void obtenerFormatosCorrecciones_returnsOkAndList() throws Exception {
        when(formatoFacade.obtenerFormatosEnCorrecciones()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/reportes/formatos/correcciones")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        verify(formatoFacade, times(1)).obtenerFormatosEnCorrecciones();
        verifyNoMoreInteractions(formatoFacade);
    }

    @Test
    void obtenerFormatosRevision_returnsOkAndList() throws Exception {
        when(formatoFacade.obtenerFormatosEnRevision()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/reportes/formatos/revision")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        verify(formatoFacade, times(1)).obtenerFormatosEnRevision();
        verifyNoMoreInteractions(formatoFacade);
    }

    @Test
    void obtenerFormatAprobados_returnsOkAndList() throws Exception {
        when(formatoFacade.obtenerFormatosAprobados()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/reportes/formatos/aprobados")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        verify(formatoFacade, times(1)).obtenerFormatosAprobados();
        verifyNoMoreInteractions(formatoFacade);
    }

    @Test
    void obtenerFormatAprobadosSinEvaluadores_returnsOkAndList() throws Exception {
        when(formatoFacade.obtenerFormatosAprobadosSinEvaluadores()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/reportes/formatos/aprobados/sinevaluadores")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        verify(formatoFacade, times(1)).obtenerFormatosAprobadosSinEvaluadores();
        verifyNoMoreInteractions(formatoFacade);
    }

    @Test
    void obtenerFormatAprobadosSinAnteproyecto_returnsOkAndList() throws Exception {
        when(formatoFacade.obtenerFormatosAprobadosSinAnteproyecto()).thenReturn(List.of(sampleDto));

        mockMvc.perform(get("/reportes/formatos/aprobados/sinanteproyecto")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        verify(formatoFacade, times(1)).obtenerFormatosAprobadosSinAnteproyecto();
        verifyNoMoreInteractions(formatoFacade);
    }
}
