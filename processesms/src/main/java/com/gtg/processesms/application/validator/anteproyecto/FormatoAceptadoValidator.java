package com.gtg.processesms.application.validator.anteproyecto;

import com.gtg.processesms.application.dto.AnteproyectoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FormatoAceptadoValidator extends AnteproyectoValidator {

    private final FormatoRepositoryPort formatoRepository;

    @Override
    public void validate(Object obj) {
        AnteproyectoSubmitDTO dto = (AnteproyectoSubmitDTO) obj;

        if (dto.getFormatoId() == null) {
            throw new ValidationException("Debe proporcionar el formatoId.");
        }

        var opt = formatoRepository.findById(dto.getFormatoId());
        if (opt.isEmpty()) throw new ValidationException("Formato no encontrado id=" + dto.getFormatoId());

        var formato = opt.get();

        if (!formato.getEstado().equals(DecisionCoordinador.Aprobado)) {
            throw new ValidationException(
                    "Solo es posible enviar un anteproyecto cuando el Formato A está en estado 'Aprobado'. " + "Estado actual: " + formato.getEstado());
        }
        checkNext(dto);
    }
}
