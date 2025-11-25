package com.gtg.processesms.application.validator.evaluacion;

import com.gtg.processesms.application.dto.EvaluacionSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.port.out.FormatoVersionRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EstadoEvaluacionValidator extends EvaluacionValidator {
    private final FormatoVersionRepositoryPort formatoVersionRepository;

    @Override
    public void validate(EvaluacionSubmitDTO dto) {
        System.out.println("Validando estado evaluacion");
        if (dto == null || dto.getFormatoId() == null) {
            throw new ValidationException("FormatoId es obligatorio para la evaluación");
        }

        var versionOpt = formatoVersionRepository.findTopByFormatoIdOrderByIdDesc(dto.getFormatoId());
        if (versionOpt.isEmpty()) {
            throw new ValidationException("No se encontró ninguna versión para el formato id=" + dto.getFormatoId());
        }
        var formatoVersion = versionOpt.get();

        if (formatoVersion.getEstadoLocal() != DecisionCoordinador.En_Revision) {
            throw new ValidationException("Solo se puede evaluar un formato cuando su estado es 'En_Revision'. Estado actual: " + formatoVersion.getEstadoLocal());
        }

        checkNext(dto);
    }
}
