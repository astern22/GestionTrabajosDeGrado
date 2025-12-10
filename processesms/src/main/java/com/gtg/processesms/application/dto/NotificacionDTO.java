package com.gtg.processesms.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificacionDTO {
    private UUID id;
    private String tipoEvento;
    private String titulo;
    private List<String> estudiantesEmail;
    private String docenteEmail;
    private List<String> coordinadoresEmail;
    private String jefeDepartamentoEmail;
    private List<String> evaluadoresEmail;
}
