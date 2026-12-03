package com.viciobit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //id interno generado por MariaDB
    private Long id;

    @Column(nullable = false, unique = true, length = 128) //id del usuario proporcionado por Firebase
    private String uid;

    @Column(nullable = false, length = 260)
    private String email;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 255)
    private String direccionEnvio;

    @Enumerated(EnumType.STRING) //almacena directamente el rol, en lugar de su posición numérica dentro del enumerado
    @Column(nullable = false, length = 20)
    private Rol rol;

    @Column(nullable = false)
    private LocalDate fechaAlta;
}