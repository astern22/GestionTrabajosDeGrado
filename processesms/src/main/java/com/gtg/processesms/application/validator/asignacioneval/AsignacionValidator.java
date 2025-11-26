package com.gtg.processesms.application.validator.asignacioneval;

import com.gtg.processesms.domain.exception.ValidationException;

public abstract class AsignacionValidator {
    protected AsignacionValidator next;

    public AsignacionValidator linkWith(AsignacionValidator next) {
        this.next = next;
        return next;
    }

    public abstract void validate(Object dto) throws ValidationException;

    protected void checkNext(Object dto) {
        if (next != null) next.validate(dto);
    }
}
