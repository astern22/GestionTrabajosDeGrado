package com.gtg.processesms.application.validator;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;

public class ReenvioStateValidator extends FormatoValidator {

    private final FormatoRepositoryPort formatoRepository;

    public ReenvioStateValidator(FormatoRepositoryPort formatoRepository) {
        this.formatoRepository = formatoRepository;
    }

    @Override
    public void validate(FormatoSubmitDTO dto) {
        if (dto.getFormatoId() != null) {
            // Si existe un formato y ya tiene 3 intentos, no permitir reenvío
            // Para esto usamos countVersionsByFormatoId como proxy (o podrías obtener aggregate)
            int versions = formatoRepository.countVersionsByFormatoId(dto.getFormatoId());
            if (versions >= 3) {
                throw new ValidationException("No se puede reenviar. Alcanzado número máximo de intentos.");
            }
        }
        checkNext(dto);
    }
}
