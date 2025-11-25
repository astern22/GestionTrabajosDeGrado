package com.gtg.processesms.application.validator.formato;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.FormatoAggregate;
import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class ReenvioStateValidator extends FormatoValidator {

    private final FormatoRepositoryPort formatoRepository;

    @Override
    public void validate(FormatoSubmitDTO dto) {
        if (dto.getFormatoId() == null) {
            return;
        }

        Optional<FormatoAggregate> opt = formatoRepository.findById(dto.getFormatoId());
        FormatoAggregate formato = opt.orElseThrow(
                () -> new IllegalArgumentException("Formato no encontrado id=" + dto.getFormatoId())
        );

        if (formato.getEstado() != DecisionCoordinador.Correcciones) {
            throw new ValidationException("Solo es posible reenviar cuando el formato está en estado 'Correciones'. Estado actual: " + formato.getEstado());
        }
        checkNext(dto);
    }
}
