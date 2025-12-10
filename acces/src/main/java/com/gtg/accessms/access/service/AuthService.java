package com.gtg.accessms.access.service;

import com.gtg.accessms.access.dto.RegisterRequest;
import com.gtg.accessms.access.entity.Usuario;
import com.gtg.accessms.access.keycloak.KeycloakAdminClient;
import com.gtg.accessms.access.repository.IAccessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private IAccessRepository accessRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private KeycloakAdminClient keycloakAdminClient;

    @Override
    public String register(RegisterRequest request) {

        // Validar correo duplicado
        if (accessRepository.existsByCorreo(request.getCorreo())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        // Validar correo institucional
        if (!request.getCorreo().endsWith("@unicauca.edu.co")) {
            throw new RuntimeException("El correo debe pertenecer al dominio @unicauca.edu.co");
        }

        // Validar contraseña con la misma lógica anterior
        validarContrasenia(request.getContrasenia());

        // Guardar usuario en BD LOCAL (contraseña cifrada)
        Usuario nuevo = Usuario.builder()
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .celular(request.getCelular())
                .correo(request.getCorreo())
                .contrasenia(passwordEncoder.encode(request.getContrasenia()))
                .rol(request.getRol())
                .programa(request.getPrograma())
                .build();

        accessRepository.save(nuevo);

        // Registrar en KEYCLOAK (con contraseña en texto plano)
        keycloakAdminClient.crearUsuarioConRol(
                request.getCorreo(),
                request.getContrasenia(),
                request.getRol().name().toLowerCase()
        );

        return "Usuario registrado correctamente";
    }

    private void validarContrasenia(String contrasenia) {

        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;
        boolean tieneCaracterEspecial = false;

        for (char c : contrasenia.toCharArray()) {
            if (Character.isUpperCase(c)) tieneMayuscula = true;
            else if (Character.isLowerCase(c)) tieneMinuscula = true;
            else if (Character.isDigit(c)) tieneNumero = true;
            else if (!Character.isLetterOrDigit(c)) tieneCaracterEspecial = true;
        }

        boolean tieneLongitudMinima = contrasenia.length() >= 6;

        if (!tieneLongitudMinima || !tieneMayuscula || !tieneMinuscula || !tieneNumero || !tieneCaracterEspecial) {

            String mensaje = "La contraseña debe tener al menos: ";

            if (!tieneLongitudMinima) mensaje += "6 caracteres, ";
            if (!tieneMayuscula) mensaje += "una letra mayúscula, ";
            if (!tieneMinuscula) mensaje += "una letra minúscula, ";
            if (!tieneNumero) mensaje += "un número, ";
            if (!tieneCaracterEspecial) mensaje += "un carácter especial, ";

            mensaje = mensaje.substring(0, mensaje.length() - 2); // quitar coma final

            throw new RuntimeException(mensaje);
        }
    }
}
