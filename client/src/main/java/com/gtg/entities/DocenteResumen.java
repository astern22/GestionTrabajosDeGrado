package com.gtg.entities;

import lombok.Data;

@Data
public class DocenteResumen {
    private Long id;
    private String nombre;
    private String correo;

    @Override
    public String toString() {
        return nombre + " (" + correo + ")";
    }
}
