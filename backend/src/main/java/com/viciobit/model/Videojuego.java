package com.viciobit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "videojuegos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 1000)
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2) //maximo 10 digitos, y 2 decimales
    private BigDecimal precio;

    @Column(nullable = false)
    private Integer stock;

    @Column(length = 1000)
    private String imagenUrl;

    @Column(nullable = false)
    private boolean activo;

    @Column(nullable = false)
    private boolean destacado;

    @Column(nullable = false)
    private LocalDate fechaAlta;

    @ManyToOne(fetch = FetchType.LAZY) //el genero se carga cuando se necesita acceder a este
    @JoinColumn(name = "genero_id", nullable = false)
    private Genero genero;

    @Enumerated(EnumType.STRING) //almacena directamente PC, PS5, XBOX o SWITCH, en lugar de su posición numérica dentro del enumerado
    @Column(nullable = false, length = 20)
    private Plataforma plataforma;

    @Column(nullable = false)
    private Integer pegi;
}