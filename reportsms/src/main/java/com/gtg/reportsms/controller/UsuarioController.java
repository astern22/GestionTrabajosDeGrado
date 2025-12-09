package com.gtg.reportsms.controller;

import com.gtg.reportsms.dto.UsuarioReporteDTO;
import com.gtg.reportsms.service.UsuarioFacade;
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
public class UsuarioController {
    private final UsuarioFacade usuarioFacade;

    @GetMapping("/docentes/por-anteproyecto/{id}")
    public ResponseEntity<List<UsuarioReporteDTO>> obtenerDocentesPorAnteproyecto(@PathVariable("id") UUID anteproyectoId) {
        return ResponseEntity.ok(usuarioFacade.obtenerDocentesPorAnteproyecto(anteproyectoId));
    }
}
