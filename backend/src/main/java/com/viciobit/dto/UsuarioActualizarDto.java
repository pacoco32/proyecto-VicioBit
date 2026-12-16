package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioActualizarDto {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre no puede superar los 150 caracteres")
    @Schema(description = "Nombre del usuario", example = "Cliente de ejemplo")
    private String nombre;

    //No ponemos @NotBlank porque es opcional
    @Size(max = 255, message = "La dirección de envío no puede superar los 255 caracteres")
    @Schema(description = "Dirección de envío", example = "Calle Real 1, Granada")
    private String direccionEnvio;

    public UsuarioActualizarDto() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }
}