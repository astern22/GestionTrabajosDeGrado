package com.gtg.processesms.infrastructure.adapter.rest;

import com.gtg.processesms.application.dto.FormatoResponseDTO;
import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.application.service.FormatoApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/processes/formato")
@RequiredArgsConstructor
public class FormatoController {
    private final FormatoApplicationService applicationService;

    @PostMapping("/submit")
    public ResponseEntity<FormatoResponseDTO> submitFormato(@Validated @RequestBody FormatoSubmitDTO dto) {
        // TODO: aquí tu equipo de seguridad debe validar roles/permiso para quien envía (enviadoPorId)
        FormatoResponseDTO response = applicationService.submitFormato(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
