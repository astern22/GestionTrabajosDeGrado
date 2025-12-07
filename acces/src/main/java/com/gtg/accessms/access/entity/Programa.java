package com.gtg.accessms.access.entity;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Programa {
    IngenieriaDeSistemas,
    IngenieriaElectronicaYTelecomunicaciones,
    AutomaticaIndustrial,
    TecnologiaIndustrial;

    @JsonCreator
    public static Programa fromString(String value) {
        for (Programa programa : Programa.values()) {
            if (programa.name().equalsIgnoreCase(value)) {
                return programa;
            }
        }
        throw new IllegalArgumentException("Programa inválido: " + value);
    }
}