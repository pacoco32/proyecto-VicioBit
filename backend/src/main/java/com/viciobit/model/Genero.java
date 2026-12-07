package com.viciobit.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "generos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Genera id solo y secuencial
    private Long id;

    @Column(nullable = false, unique = true, length = 150) //Longitud por poner
    private String nombre;

    @Column(length = 260) //Longitud por poner
    private String descripcion;
}