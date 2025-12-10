package com.gtg.processesms.application.validator.evaluacion;

import com.gtg.processesms.application.dto.EvaluacionSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import com.gtg.processesms.domain.port.out.FormatoVersionRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MaxAttemptsAfterEvaluationValidator extends EvaluacionValidator {
    private final FormatoRepositoryPort formatoRepository;
    private final FormatoVersionRepositoryPort formatoVersionRepository;

    @Override
    public void validate(EvaluacionSubmitDTO dto) {
        System.out.println("MaxAttemptsAfterEvaluationValidator.validate - entrada. dto.formatoId=" + (dto==null? "null": dto.getFormatoId()));
        if (dto == null || dto.getFormatoId() == null) {
            throw new ValidationException("FormatoId es obligatorio para la evaluación");
        }

        var formatoOpt = formatoRepository.findById(dto.getFormatoId());
        if (formatoOpt.isEmpty()) {
            throw new ValidationException("Formato no encontrado id=" + dto.getFormatoId());
        }
        var formato = formatoOpt.get();

        int versions = formatoVersionRepository.countByFormatoId(formato.getFormatoId());

        System.out.println("pene");
        System.out.println(formato.getIntentos());

        if (formato.getIntentos() >= formato.getMaxIntentos()
                && dto.getDecision() == DecisionCoordinador.Correcciones) {
            throw new ValidationException(String.format("No se puede enviar a 'Correcciones' después de %d intentos. Solo puede ser 'Aprobado' o 'Rechazado'.", formato.getMaxIntentos()));
        }
        checkNext(dto);
    }
}