package com.gtg.processesms.application.validator.formato;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ModalidadValidator extends FormatoValidator {
    @Override
    public void validate(FormatoSubmitDTO dto) {
        if (dto.getModalidad() == null) {
            throw new ValidationException("Modalidad inválida");
        }
        checkNext(dto);
    }
}