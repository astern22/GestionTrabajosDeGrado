package com.gtg.processesms.application.validator;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ReenvioStateValidator extends FormatoValidator {

    private final FormatoRepositoryPort formatoRepository;

    @Override
    public void validate(FormatoSubmitDTO dto) {
        System.out.println("Validando formato");
        if (dto.getFormatoId() != null) {
            int versions = formatoRepository.countVersionsByFormatoId(dto.getFormatoId());
            if (versions >= 3) {
                throw new ValidationException("No se puede reenviar. Alcanzado número máximo de intentos.");
            }
        }
        checkNext(dto);
    }
}
