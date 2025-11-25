package com.gtg.reportsms.dto;

import com.gtg.reportsms.entity.enums.Programa;
import com.gtg.reportsms.entity.enums.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioReporteDTO {
    private UUID id;
    private String nombres;
    private String apellidos;
    private String celular;
    private Programa programa;
    private Rol rol;
    private String correo;
}

