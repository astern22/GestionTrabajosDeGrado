package com.gtg.processesms.application.validator.formato;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EstudiantesSinFormatosActivosValidator extends FormatoValidator {

    private final FormatoRepositoryPort formatoRepository;

    @Override
    public void validate(FormatoSubmitDTO dto) {
        if (dto.getFormatoId() != null) {
            checkNext(dto);
            return;
        }

        if (dto.getEstudianteCorreo1() != null &&
                (formatoRepository.existsFormatoEnRevisionByEstudianteCorreo(dto.getEstudianteCorreo1())
                        || formatoRepository.existsFormatoAprobadoByEstudianteCorreo(dto.getEstudianteCorreo1())
                        || formatoRepository.existsFormatoCorreccionesByEstudianteCorreo(dto.getEstudianteCorreo1())
                        || formatoRepository.existsFormatoCorreccionesByEstudianteCorreo(dto.getEstudianteCorreo1()))) {

            throw new ValidationException("El estudiante "+ dto.getEstudianteCorreo1() +" ya tiene un formato activo");
        }

        // estudiante2 (si existe)
        if (dto.getEstudianteCorreo2() != null && (formatoRepository.existsFormatoEnRevisionByEstudianteCorreo(dto.getEstudianteCorreo2()))
                || formatoRepository.existsFormatoAprobadoByEstudianteCorreo(dto.getEstudianteCorreo2())
                || formatoRepository.existsFormatoCorreccionesByEstudianteCorreo(dto.getEstudianteCorreo2())
                || formatoRepository.existsFormatoCorreccionesByEstudianteCorreo(dto.getEstudianteCorreo2())) {
            throw new ValidationException("El estudiante"+ dto.getEstudianteCorreo2() +" ya tiene un formato activo");
        }
        checkNext(dto);
    }
}
