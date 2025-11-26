package com.gtg.processesms.application.validator.formato;

import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.enums.Rol;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EstudianteTipoValidator extends FormatoValidator {

    private final UsuarioRepositoryPort usuarioRepository;

    @Override
    public void validate(FormatoSubmitDTO dto) {

        if (dto.getEstudianteCorreo1() == null && dto.getEstudianteCorreo2() == null) {
            throw new ValidationException("Se requiere al menos un estudiante.");
        }

        validarEstudiante(dto.getEstudianteCorreo1(), "estudiante 1");
        validarEstudiante(dto.getEstudianteCorreo2(), "estudiante 2");

        checkNext(dto);
    }

    private void validarEstudiante(String email, String label) {
        if (email == null) {
            return;
        }

        var user = usuarioRepository.findByCorreo(email)
                .orElseThrow(() -> new ValidationException("El " + label + " con correo " + email + " no existe"));

        if (user.getRol() != Rol.Estudiante) {
            throw new ValidationException("El " + label + " con correo " + email + " no es un usuario de tipo estudiante");
        }
    }
}
