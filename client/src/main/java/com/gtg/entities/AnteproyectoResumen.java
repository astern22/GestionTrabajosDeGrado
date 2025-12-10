package com.gtg.entities;

import lombok.Data;

import java.util.UUID;

@Data
public class AnteproyectoResumen {
    private UUID id;
    private UUID idFormato;
    private String formatoTitulo;
    private String archivoPath;
    private String fechaSubida;
    private String estado;
    private UUID idDocente;
    private String docenteNombre;
    private String docenteCorreo;
    private UUID idEstudiante1;
    private String estudiante1Nombre;
    private String estudiante1Correo;
    private UUID idEstudiante2;
    private String estudiante2Nombre;
    private String estudiante2Correo;
}
