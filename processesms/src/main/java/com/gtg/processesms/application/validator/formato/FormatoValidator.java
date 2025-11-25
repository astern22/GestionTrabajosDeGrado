package com.gtg.processesms.application.validator.formato;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;

public abstract class FormatoValidator {
    protected FormatoValidator next;

    public FormatoValidator linkWith(FormatoValidator next) {
        this.next = next;
        return next;
    }

    public abstract void validate(FormatoSubmitDTO dto) throws ValidationException;

    protected void checkNext(FormatoSubmitDTO dto) throws jakarta.validation.ValidationException {
        if (next != null) next.validate(dto);
    }
}
