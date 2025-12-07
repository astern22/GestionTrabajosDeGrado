package com.gtg.accessms.access.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Entity
@Table(name = "usuario", schema = "gtg")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String nombres;

    @Column(nullable = false)
    private String apellidos;

    private String celular;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Programa programa;  // Enum tipo STRING

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;  // Enum tipo STRING

    @Column(unique = true, nullable = false)
    private String correo;

    @Column(nullable = false)
    private String contrasenia;
}
