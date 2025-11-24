package com.gtg.processesms.application.validator;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.Modalidad;

public class CartaAceptacionValidator extends FormatoValidator {
    @Override
    public void validate(FormatoSubmitDTO dto) {
        if (Modalidad.Practica_Profesional.equals(dto.getModalidad())
                && (dto.getCartaAceptacionPath() == null || dto.getCartaAceptacionPath().isBlank())) {
            throw new ValidationException("Carta de aceptación obligatoria para Práctica Profesional");
        }
        checkNext(dto);
    }
}