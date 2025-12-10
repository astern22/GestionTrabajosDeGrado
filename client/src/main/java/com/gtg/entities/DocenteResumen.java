package com.gtg.entities;

import lombok.Data;

import java.util.UUID;

@Data
public class DocenteResumen {
    private UUID id;
    private String nombre;
    private String correo;

    @Override
    public String toString() {
        return nombre + " (" + correo + ")";
    }
}
