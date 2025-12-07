package com.gtg.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    private UUID id;
    private String nombres;
    private String apellidos;
    private String celular;
    private String programa;
    private String rol;
    private String correo;
    private String contrasenia;
    private String token;
}
