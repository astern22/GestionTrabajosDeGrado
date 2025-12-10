package com.gtg.reportsms.controller;

import com.gtg.reportsms.dto.UsuarioReporteDTO;
import com.gtg.reportsms.service.UsuarioFacade;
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
public class UsuarioController {

    private final UsuarioFacade usuarioFacade;

    @GetMapping("/docentes/por-anteproyecto/{id}")
    @Operation(
            summary = "Obtener docentes por anteproyecto",
            description = "Retorna la lista de docentes asociados a un anteproyecto específico. " +
                    "No incluye información sensible de los docentes."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de docentes obtenida correctamente"),
            @ApiResponse(responseCode = "404", description = "Anteproyecto no encontrado")
    })
    public ResponseEntity<List<UsuarioReporteDTO>> obtenerDocentesPorAnteproyecto(
            @Parameter(description = "ID del anteproyecto para el cual se buscan los docentes")
            @PathVariable("id") UUID anteproyectoId) {
        return ResponseEntity.ok(usuarioFacade.obtenerDocentesPorAnteproyecto(anteproyectoId));
    }
}
