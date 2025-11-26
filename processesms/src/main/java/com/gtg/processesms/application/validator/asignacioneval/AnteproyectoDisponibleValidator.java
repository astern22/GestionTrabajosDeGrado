package com.gtg.processesms.application.validator.asignacioneval;

import com.gtg.processesms.application.dto.AsignarEvaluadoresSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.port.out.AnteproyectoRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AnteproyectoDisponibleValidator extends AsignacionValidator {
    private final AnteproyectoRepositoryPort anteproyectoRepository;

    @Override
    public void validate(Object obj) {
        AsignarEvaluadoresSubmitDTO dto = (AsignarEvaluadoresSubmitDTO) obj;
        System.out.println("Validando anteproyecto disponible");
        var anteOpt = anteproyectoRepository.findById(dto.getAnteproyectoId());
        if (anteOpt.isEmpty()) throw new ValidationException("Anteproyecto no encontrado id=" + dto.getAnteproyectoId());
        var ante = anteOpt.get();

        if (!ante.getEstado().name().equalsIgnoreCase("En_Revision")) {
            throw new ValidationException("El anteproyecto no está disponible para asignación de evaluadores. Estado actual: " + (ante.getEstado() != null ? ante.getEstado().name() : "null"));
        }
        checkNext(dto);
    }
}
