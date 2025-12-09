package com.gtg.reportsms.controller;

import com.gtg.reportsms.dto.AnteproyectoReporteDTO;
import com.gtg.reportsms.service.AnteproyectoFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reportes/anteproyecto")
@RequiredArgsConstructor
public class AnteproyectoController {
    private final AnteproyectoFacade anteproyectoFacade;

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerAnteproyectosPorUsuario(@PathVariable UUID usuarioId) {
        return ResponseEntity.ok(anteproyectoFacade.obtenerPorUsuario(usuarioId));
    }

    @GetMapping("/todos")
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerTodosAnteproyectos() {
        return ResponseEntity.ok(anteproyectoFacade.obtenerTodos());
    }

    @GetMapping("/revision")
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerAnteproyectosRevision() {
        return ResponseEntity.ok(anteproyectoFacade.obtenerEnRevision());
    }

    @GetMapping("/revision/{jefeId}")
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerRevisionPorJefe(@PathVariable UUID jefeId) {
        return ResponseEntity.ok(anteproyectoFacade.obtenerEnRevisionPorJefe(jefeId));
    }

    @GetMapping("/todos/{jefeId}")
    public ResponseEntity<List<AnteproyectoReporteDTO>> obtenerPorProgramaDeJefe(@PathVariable UUID jefeId) {
        return ResponseEntity.ok(anteproyectoFacade.obtenerPorProgramaDeJefe(jefeId));
    }

}
