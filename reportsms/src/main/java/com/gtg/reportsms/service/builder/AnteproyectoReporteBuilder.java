package com.gtg.reportsms.service.builder;

import com.gtg.reportsms.dto.AnteproyectoReporteDTO;
import com.gtg.reportsms.entity.Anteproyecto;
import org.springframework.stereotype.Component;

@Component
public class AnteproyectoReporteBuilder {
    public AnteproyectoReporteDTO build(Anteproyecto anteProyecto) {
        return AnteproyectoReporteDTO.builder()
                .id(anteProyecto.getId())
                .idFormato(anteProyecto.getFormato().getId())
                .formatoTitulo(anteProyecto.getFormato().getTitulo())
                .idDocente(anteProyecto.getDocente().getId())
                .docenteNombre(anteProyecto.getDocente().getNombres() + " " + anteProyecto.getDocente().getApellidos())
                .docenteCorreo(anteProyecto.getDocente().getCorreo())
                .idEstudiante1(anteProyecto.getFormato().getEstudiante1().getId())
                .estudiante1Nombre(anteProyecto.getFormato().getEstudiante1().getNombres() + " " + anteProyecto.getFormato().getEstudiante1().getApellidos())
                .estudiante1Correo(anteProyecto.getFormato().getEstudiante1().getCorreo())
                .idEstudiante2(anteProyecto.getFormato().getEstudiante2() != null
                        ? anteProyecto.getFormato().getEstudiante2().getId()
                        : null)
                .estudiante2Nombre(anteProyecto.getFormato().getEstudiante2() != null
                        ? anteProyecto.getFormato().getEstudiante2().getNombres() + " " + anteProyecto.getFormato().getEstudiante2().getApellidos()
                        : null)
                .estudiante2Correo(anteProyecto.getFormato().getEstudiante2() != null
                        ? anteProyecto.getFormato().getEstudiante2().getCorreo()
                        : null)
                .archivoPath(anteProyecto.getArchivoPath())
                .fechaSubida(anteProyecto.getFechaSubida())
                .estado(anteProyecto.getEstado())
                .build();
    }
}
