package com.gtg.processesms.application.validator.formato;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.Modalidad;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CartaAceptacionValidator extends FormatoValidator {
    @Override
    public void validate(FormatoSubmitDTO dto) throws jakarta.validation.ValidationException {
        if (dto.getModalidad() == Modalidad.Practica_Profesional
                && (dto.getCartaAceptacionPath() == null || dto.getCartaAceptacionPath().isBlank())) {
            throw new ValidationException("Carta de aceptación obligatoria para Práctica Profesional");
        }
        checkNext(dto);
    }
}