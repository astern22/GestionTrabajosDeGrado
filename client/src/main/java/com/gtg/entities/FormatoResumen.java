package com.gtg.entities;

import lombok.Data;

import java.util.UUID;

@Data
public class FormatoResumen {
    private UUID id;

    // Información principal del formato
    private String titulo;
    private String modalidad;
    private String estado;
    private String fecha;

    // Datos del docente (director / codirector)
    private String director;
    private String coDirector;

    // Datos de los estudiantes
    private UUID idEstudiante1;
    private String estudiante1Nombre;
    private String estudiante1Correo;

    private UUID idEstudiante2;
    private String estudiante2Nombre;
    private String estudiante2Correo;

    // Versionado y observaciones
    private String version;
    private String observaciones;

    // Objetivos
    private String objetivosGenerales;
    private String objetivosEspecificos;

    // Rutas de archivos
    private String archivoFormatoPath;
    private String cartaAceptacion;
}
