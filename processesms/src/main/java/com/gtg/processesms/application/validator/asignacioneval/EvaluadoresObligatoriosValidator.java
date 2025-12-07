package com.gtg.processesms.application.validator.asignacioneval;

import com.gtg.processesms.application.dto.AsignarEvaluadoresSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;

public class EvaluadoresObligatoriosValidator extends AsignacionValidator{
    @Override
    public void validate(Object dto) {
        if (!(dto instanceof AsignarEvaluadoresSubmitDTO data)) {
            throw new ValidationException("DTO inválido para asignar evaluadores");
        }

        if (data.getEvaluadoresIds() == null || data.getEvaluadoresIds().size() != 2) {
            throw new ValidationException("Debe seleccionar exactamente 2 evaluadores.");
        }

        checkNext(dto);
    }
}
