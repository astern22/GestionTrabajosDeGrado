package com.gtg.processesms.application.validator.anteproyecto;

import com.gtg.processesms.application.dto.AnteproyectoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class FormatoAceptadoValidator extends AnteproyectoValidator {

    private final FormatoRepositoryPort formatoRepository;

    @Override
    public void validate(Object obj) {
        AnteproyectoSubmitDTO dto = (AnteproyectoSubmitDTO) obj;
        if (dto.getFormatoId() == null) {
            checkNext(dto);
            return;
        }
        var opt = formatoRepository.findById(dto.getFormatoId());
        if (opt.isEmpty()) throw new ValidationException("Formato no encontrado id=" + dto.getFormatoId());
        var formato = opt.get();
        if (formato.getEstado().name().equalsIgnoreCase("Aprobado") == false && formato.getEstado().name().equalsIgnoreCase("Aprobado") != true) {
            // We want to ensure estado == Aprobado
            if (formato.getEstado().name().equalsIgnoreCase("Aprobado") == false && formato.getEstado().name().equals("Aprobado") == false) {
                // clearer:
            }
        }
        // Simpler check:
        if (!formato.getEstado().name().equalsIgnoreCase("Aprobado")) {
            throw new ValidationException("Solo es posible enviar un anteproyecto cuando el formato está en estado 'Aprobado'. Estado actual: " + formato.getEstado());
        }
        checkNext(dto);
    }
}
