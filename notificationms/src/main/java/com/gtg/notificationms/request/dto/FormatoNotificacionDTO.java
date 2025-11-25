package com.gtg.notificationms.request.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class FormatoNotificacionDTO {
    private UUID id;
    private String tipoEvento;
    private String titulo;
    private List<String> estudiantesEmail;
    private String docenteEmail;
    private List<String> coordinadoresEmail;
    private String jefeDepartamentoEmail;
}