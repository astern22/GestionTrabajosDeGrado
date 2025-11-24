package com.gtg.processesms.domain.event;

import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
public class FormatoSubmittedEvent {
    private final UUID formatoVersionId;
    private final String titulo;
    private final List<String> coordinadoresEmails;

    public FormatoSubmittedEvent(UUID formatoVersionId, String titulo, List<String> coordinadoresEmails) {
        this.formatoVersionId = formatoVersionId;
        this.titulo = titulo;
        this.coordinadoresEmails = coordinadoresEmails;
    }
}
