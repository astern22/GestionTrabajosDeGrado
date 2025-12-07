package com.gtg.processesms.application.validator.asignacioneval;

import com.gtg.processesms.application.dto.AsignarEvaluadoresSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;

import java.util.HashSet;

public class EvaluadoresRepetidosValidator extends AsignacionValidator{
    @Override
    public void validate(Object dto) {
        System.out.println("Validando asignacion de evaluadores");
        if (!(dto instanceof AsignarEvaluadoresSubmitDTO data)) {
            throw new ValidationException("DTO inválido para asignar evaluadores");
        }

        if (data.getEvaluadoresIds() == null || data.getEvaluadoresIds().isEmpty()) {
            throw new ValidationException("Debe enviar evaluadores.");
        }

        var ids = data.getEvaluadoresIds();
        var unique = new HashSet<>(ids);

        if (unique.size() != ids.size()) {
            throw new ValidationException("No se puede asignar el mismo evaluador más de una vez.");
        }

        checkNext(dto);
    }
}
