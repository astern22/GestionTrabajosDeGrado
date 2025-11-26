package com.gtg.processesms.application.validator.anteproyecto;

import com.gtg.processesms.domain.exception.ValidationException;

public abstract class AnteproyectoValidator {
    protected AnteproyectoValidator next;

    public AnteproyectoValidator linkWith(AnteproyectoValidator next) {
        this.next = next;
        return next;
    }

    public abstract void validate(Object dto) throws ValidationException;

    protected void checkNext(Object dto) {
        if (next != null) next.validate(dto);
    }
}
