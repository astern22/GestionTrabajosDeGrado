package com.gtg.reportsms.controller;

import com.gtg.reportsms.dto.FormatoReporteDTO;
import com.gtg.reportsms.service.FormatoFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class FormatoController {
    private final FormatoFacade formatoFacade;

    @GetMapping("/formatos/{usuarioId}")
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosPorUsuario(@PathVariable UUID usuarioId) {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosPorUsuario(usuarioId));
    }

    @GetMapping("/formatos")
    public ResponseEntity<List<FormatoReporteDTO>> obtenerTodosFormatos() {
        return ResponseEntity.ok(formatoFacade.obtenerTodosFormatos());
    }

    @GetMapping("/formatos/correcciones")
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosCorrecciones() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosEnCorrecciones());
    }

    @GetMapping("/formatos/revision")
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosRevision() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosEnRevision());
    }

    @GetMapping("/formatos/aprobados")
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatAprobados() {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosAprobados());
    }

    // Borrar
    @GetMapping("/correcciones/usuario/{usuarioId}")
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosEnCorreccionPorUsuario(@PathVariable UUID usuarioId) {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosEnCorreccionesPorUsuario(usuarioId));
    }

    @GetMapping("/revision/usuario/{usuarioId}")
    public ResponseEntity<List<FormatoReporteDTO>> obtenerFormatosEnRevisionPorUsuario(@PathVariable UUID usuarioId) {
        return ResponseEntity.ok(formatoFacade.obtenerFormatosEnRevisionPorUsuario(usuarioId));
    }
}