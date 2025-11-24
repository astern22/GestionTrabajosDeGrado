package com.gtg.processesms.application.validator;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ModalidadValidator extends FormatoValidator {
    @Override
    public void validate(FormatoSubmitDTO dto) {
        System.out.println("Validando modalidad");
        if (dto.getModalidad() == null) {
            throw new ValidationException("Modalidad inválida");
        }
        checkNext(dto);
    }
}