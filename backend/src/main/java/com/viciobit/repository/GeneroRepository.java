package com.viciobit.repository;

import com.viciobit.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

//Para acceder a la BBDD
//Genero: entidad sobre la que trabaja el repositorio.
//Long: tipo de dato de su clave primaria (id).
public interface GeneroRepository extends JpaRepository<Genero, Long> {

    //Comprueba si existe un genero con ese nombre, ignorando mayusculas y minusculas
    boolean existsByNombreIgnoreCase(String nombre);

    //Comprueba si existe otro genero con ese nombre, excluyendo el ID del genero que estamos modificando
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}