package com.gtg.processesms.application.validator;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;

public class EstudiantesSinFormatosEnRevisionValidator extends FormatoValidator {

    private final FormatoRepositoryPort formatoRepository;
    private final UsuarioRepositoryPort usuarioRepository;

    public EstudiantesSinFormatosEnRevisionValidator(FormatoRepositoryPort formatoRepository,
                                                     UsuarioRepositoryPort usuarioRepository) {
        this.formatoRepository = formatoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void validate(FormatoSubmitDTO dto) {
        // Verificar que estudiante1 no tenga otro formato en revisión
        if (dto.getEstudianteCorreo1() != null && formatoRepository.existsFormatoEnRevisionByEstudianteCorreo(dto.getEstudianteCorreo1())) {
            throw new ValidationException("El estudiante 1 ya tiene un formato en revisión");
        }
        // estudiante2 (si existe)
        if (dto.getEstudianteCorreo2() != null && formatoRepository.existsFormatoEnRevisionByEstudianteCorreo(dto.getEstudianteCorreo2())) {
            throw new ValidationException("El estudiante 2 ya tiene un formato en revisión");
        }
        checkNext(dto);
    }
}
