package com.gtg.accessms.access.dto;

import com.gtg.accessms.access.entity.Programa;
import com.gtg.accessms.access.entity.Rol;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class RegisterRequest {
    private String nombres;
    private String apellidos;
    private String celular;
    private Programa programa;
    private String correo;
    private String contrasenia;
    private Rol rol;
}
