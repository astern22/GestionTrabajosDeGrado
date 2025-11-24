package com.gtg.processesms.application.validator;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.model.enums.Modalidad;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CartaAceptacionValidator extends FormatoValidator {
    @Override
    public void validate(FormatoSubmitDTO dto) throws jakarta.validation.ValidationException {
        System.out.println("CartaAceptacionValidator.validate");
        if (dto.getModalidad() == Modalidad.Practica_Profesional
                && (dto.getCartaAceptacionPath() == null || dto.getCartaAceptacionPath().isBlank())) {
            throw new ValidationException("Carta de aceptación obligatoria para Práctica Profesional");
        }
        checkNext(dto);
    }
}