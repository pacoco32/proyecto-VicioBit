package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//DTO de ENTRADA
//Recibe los datos al crear un género
//No Id porque lo asignará el servicio
//Sirve para recibir los datos que envía el cliente cuando crea o modifica un género.
public class GeneroCrearDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre no puede superar los 150 caracteres")
    @Schema(description = "Nombre", example = "Aventura")
    private String nombre;

    @Size(max = 260, message = "La descripción no puede superar los 260 caracteres")
    @Schema(description = "Descripción", example = "Juegos de aventura")
    private String descripcion;

    public GeneroCrearDTO() {}

    public GeneroCrearDTO(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
