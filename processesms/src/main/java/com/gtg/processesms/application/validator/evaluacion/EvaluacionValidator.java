package com.gtg.processesms.application.validator.evaluacion;

import com.gtg.processesms.application.dto.EvaluacionSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;

public abstract class EvaluacionValidator {
    protected EvaluacionValidator next;

    public EvaluacionValidator linkWith(EvaluacionValidator next) {
        this.next = next;
        return next;
    }

    public abstract void validate(EvaluacionSubmitDTO dto) throws ValidationException;

    protected void checkNext(EvaluacionSubmitDTO dto) {
        if (next != null) {
            next.validate(dto);
        }
    }
}
