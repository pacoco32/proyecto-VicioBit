package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.Rol;
import jakarta.validation.constraints.NotNull;

public class CambiarRolDto {

    @NotNull(message = "El rol es obligatorio")
    @Schema(description = "Rol del usuario", example = "CLIENTE")
    private Rol rol;

    public CambiarRolDto() {}

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
}