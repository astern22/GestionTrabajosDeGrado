package com.gtg.reportsms.controller;

import com.gtg.reportsms.dto.UsuarioReporteDTO;
import com.gtg.reportsms.service.UsuarioFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioFacade usuarioFacade;

    @GetMapping("/docentes/sistemas")
    public ResponseEntity<List<UsuarioReporteDTO>> obtenerDocentesSistemas() {
        return ResponseEntity.ok(usuarioFacade.obtenerDocentesIngenieriaDeSistemasDTO());
    }
}
