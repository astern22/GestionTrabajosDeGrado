package com.gtg.processesms.infrastructure.adapter.rest;

import com.gtg.processesms.application.dto.*;
import com.gtg.processesms.application.service.AnteproyectoApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/processes/anteproyecto")
@RequiredArgsConstructor
public class AnteproyectoController {
    private final AnteproyectoApplicationService anteproyectoApplicationService;

    @PostMapping("/submit")
    public ResponseEntity<AnteproyectoResponseDTO> subirAnteproyecto(@Valid @RequestBody AnteproyectoSubmitDTO dto) {
        // KeyCloack
        AnteproyectoResponseDTO response = anteproyectoApplicationService.submitAnteproyecto(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/asignar")
    public ResponseEntity<AsignarEvaluadoresResponseDTO> asignarEvaluadores(@Valid @RequestBody AsignarEvaluadoresSubmitDTO dto) {
        // KeyCloack
        AsignarEvaluadoresResponseDTO response = anteproyectoApplicationService.asignarEvaluadores(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
