package com.gtg.processesms.application.validator.asignacioneval;

import com.gtg.processesms.application.dto.AsignarEvaluadoresSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.Rol;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JefeDepartamentoValidator extends AsignacionValidator {
    private final UsuarioRepositoryPort usuarioRepository;

    @Override
    public void validate(Object obj) {
        System.out.println("Validando jefe de departamento");
        AsignarEvaluadoresSubmitDTO dto = (AsignarEvaluadoresSubmitDTO) obj;
        var jefeOpt = usuarioRepository.findById(dto.getJefeDepartamentoId());
        if (jefeOpt.isEmpty()) throw new ValidationException("Jefe de departamento no encontrado id=" + dto.getJefeDepartamentoId());
        var jefe = jefeOpt.get();
        if (jefe.getRol() != Rol.JefeDepartamento) {
            throw new ValidationException("El usuario proporcionado no es Jefe de Departamento");
        }
        checkNext(dto);
    }
}
