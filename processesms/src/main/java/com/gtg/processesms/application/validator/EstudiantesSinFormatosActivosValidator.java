package com.gtg.processesms.application.validator;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EstudiantesSinFormatosActivosValidator extends FormatoValidator {

    private final FormatoRepositoryPort formatoRepository;

    @Override
    public void validate(FormatoSubmitDTO dto) {
        System.out.println("pene");
        if (dto.getEstudianteCorreo1() != null && (formatoRepository.existsFormatoEnRevisionByEstudianteCorreo(dto.getEstudianteCorreo1())) || formatoRepository.existsFormatoCorreccionesByEstudianteCorreo(dto.getEstudianteCorreo1())) {
            throw new ValidationException("El estudiante 1 ya tiene un formato en revisión");
        }
        // estudiante2 (si existe)
        if (dto.getEstudianteCorreo2() != null && (formatoRepository.existsFormatoEnRevisionByEstudianteCorreo(dto.getEstudianteCorreo2())) || formatoRepository.existsFormatoCorreccionesByEstudianteCorreo(dto.getEstudianteCorreo2())) {
            throw new ValidationException("El estudiante 2 ya tiene un formato en revisión");
        }
        checkNext(dto);
    }
}
