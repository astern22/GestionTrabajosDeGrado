package com.gtg.processesms.application.validator.anteproyecto;

import com.gtg.processesms.application.dto.AnteproyectoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.AnteproyectoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AnteproyectoExistenteValidator extends AnteproyectoValidator {
    private final AnteproyectoRepositoryPort anteproyectoRepository;

    @Override
    public void validate(Object obj) {
        AnteproyectoSubmitDTO dto = (AnteproyectoSubmitDTO) obj;
        if (dto.getFormatoId() == null) {
            checkNext(dto);
            return;
        }
        if (anteproyectoRepository.existsByFormatoId(dto.getFormatoId())) {
            throw new ValidationException("Ya existe un anteproyecto asociado a este Formato A.");
        }
        checkNext(dto);
    }
}
