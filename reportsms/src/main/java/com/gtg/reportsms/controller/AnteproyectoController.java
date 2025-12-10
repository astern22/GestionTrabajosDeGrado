package com.gtg.reportsms.controller;

import com.gtg.reportsms.dto.AnteproyectoReporteDTO;
import com.gtg.reportsms.service.AnteproyectoFacade;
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
@RequestMapping("/reportes/anteproyecto")
@RequiredArgsConstructor
public class AnteproyectoController {

    private final AnteproyectoFacade anteproyectoFacade;

    @GetMapping("/{usuarioId}")
    @Operation(
            summary = "Obtener anteproyectos por usuario",
            description = "Retorna la lista de anteproyectos asociados a un usuario específico. " +
                    "No incluye información sensible de los estudiantes."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anteproyectos obtenidos correctamente"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerAnteproyectosPorUsuario(
            @Parameter(description = "ID del usuario") @PathVariable UUID usuarioId) {
        return ResponseEntity.ok(anteproyectoFacade.obtenerPorUsuario(usuarioId));
    }

    @GetMapping("/todos")
    @Operation(
            summary = "Obtener todos los anteproyectos",
            description = "Retorna todos los anteproyectos registrados en el sistema."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anteproyectos obtenidos correctamente")
    })
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerTodosAnteproyectos() {
        return ResponseEntity.ok(anteproyectoFacade.obtenerTodos());
    }

    @GetMapping("/revision")
    @Operation(
            summary = "Obtener anteproyectos en revisión",
            description = "Retorna los anteproyectos que se encuentran actualmente en fase de revisión."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anteproyectos en revisión obtenidos correctamente")
    })
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerAnteproyectosRevision() {
        return ResponseEntity.ok(anteproyectoFacade.obtenerEnRevision());
    }

    @GetMapping("/revision/{jefeId}")
    @Operation(
            summary = "Obtener anteproyectos en revisión por jefe",
            description = "Retorna los anteproyectos en revisión que corresponden a un jefe de programa específico."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anteproyectos en revisión obtenidos correctamente"),
            @ApiResponse(responseCode = "404", description = "Jefe no encontrado")
    })
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerRevisionPorJefe(
            @Parameter(description = "ID del jefe de programa") @PathVariable UUID jefeId) {
        return ResponseEntity.ok(anteproyectoFacade.obtenerEnRevisionPorJefe(jefeId));
    }

    @GetMapping("/todos/{jefeId}")
    @Operation(
            summary = "Obtener anteproyectos por programa de jefe",
            description = "Retorna todos los anteproyectos correspondientes al programa de un jefe de programa específico."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anteproyectos obtenidos correctamente"),
            @ApiResponse(responseCode = "404", description = "Jefe no encontrado")
    })
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerPorProgramaDeJefe(
            @Parameter(description = "ID del jefe de programa") @PathVariable UUID jefeId) {
        return ResponseEntity.ok(anteproyectoFacade.obtenerPorProgramaDeJefe(jefeId));
    }
}
