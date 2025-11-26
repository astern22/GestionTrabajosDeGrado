package com.gtg.processesms.application.validator.asignacioneval;

import com.gtg.processesms.application.dto.AsignarEvaluadoresSubmitDTO;
import com.gtg.processesms.application.validator.anteproyecto.AnteproyectoValidator;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.Rol;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class EvaluadoresProgramaValidator extends AsignacionValidator {
    private final UsuarioRepositoryPort usuarioRepository;

    @Override
    public void validate(Object obj) {
        System.out.println("Validando docentes");
        AsignarEvaluadoresSubmitDTO dto = (AsignarEvaluadoresSubmitDTO) obj;
        List<Usuario> usuarios = usuarioRepository.findAllById(dto.getEvaluadoresIds());
        if (usuarios == null || usuarios.isEmpty()) throw new ValidationException("No se encontraron evaluadores para los ids proporcionados");

        boolean allDocentes = usuarios.stream().allMatch(u -> u.getRol() == Rol.Docente);
        if (!allDocentes) throw new ValidationException("Todos los evaluadores deben tener rol de Docente");
        checkNext(dto);
    }
}
