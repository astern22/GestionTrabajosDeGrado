package com.gtg.reportsms.controller;

import com.gtg.reportsms.dto.FormatoReporteDTO;
import com.gtg.reportsms.service.FormatoFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class FormatoController {

    private final FormatoFacade formatoFacade;

    @GetMapping("/formatos/{usuarioId}")
    @Operation(summary = "Obtener formatos por usuario",
            description = "Retorna todos los formatos asociados a un usuario específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatos obtenidos correctamente"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosPorUsuario(
            @Parameter(description = "ID del usuario") @PathVariable UUID usuarioId) {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosPorUsuario(usuarioId));
    }

    @GetMapping("/formatos")
    @Operation(summary = "Obtener todos los formatos",
            description = "Retorna todos los formatos existentes en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatos obtenidos correctamente")
    })
    public ResponseEntity<List<FormatoReporteDTO>> obtenerTodosFormatos() {
        return ResponseEntity.ok(formatoFacade.obtenerTodosFormatos());
    }

    @GetMapping("/formatos/correcciones")
    @Operation(summary = "Obtener formatos en correcciones",
            description = "Retorna los formatos que están actualmente en proceso de corrección")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatos obtenidos correctamente")
    })
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosCorrecciones() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosEnCorrecciones());
    }

    @GetMapping("/formatos/revision")
    @Operation(summary = "Obtener formatos en revisión",
            description = "Retorna los formatos que están en fase de revisión")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatos obtenidos correctamente")
    })
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosRevision() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosEnRevision());
    }

    @GetMapping("/formatos/aprobados")
    @Operation(summary = "Obtener formatos aprobados",
            description = "Retorna los formatos que ya han sido aprobados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatos obtenidos correctamente")
    })
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatAprobados() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosAprobados());
    }

    @GetMapping("/formatos/aprobados/sinevaluadores")
    @Operation(summary = "Formatos aprobados sin evaluadores",
            description = "Retorna los formatos aprobados que no tienen evaluadores asignados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatos obtenidos correctamente")
    })
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatAprobadosSinEvaluadores() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosAprobadosSinEvaluadores());
    }

    @GetMapping("/formatos/aprobados/sinanteproyecto")
    @Operation(summary = "Formatos aprobados sin anteproyecto",
            description = "Retorna los formatos aprobados que aún no tienen un anteproyecto asociado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Formatos obtenidos correctamente")
    })
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatAprobadosSinAnteproyecto() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosAprobadosSinAnteproyecto());
    }
}
