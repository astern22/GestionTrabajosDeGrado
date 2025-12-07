package com.gtg.entities;

import lombok.Data;

@Data
public class AnteproyectoResumen {
    private Long id;
    private Long idFormato;
    private String formatoTitulo;
    private String archivoPath;
    private String fechaSubida;
    private String estado;
    private Long idDocente;
    private String docenteNombre;
    private String docenteCorreo;
    private Long idEstudiante1;
    private String estudiante1Nombre;
    private String estudiante1Correo;
    private Long idEstudiante2;
    private String estudiante2Nombre;
    private String estudiante2Correo;
}
