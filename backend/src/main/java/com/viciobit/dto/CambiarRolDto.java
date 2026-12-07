package com.viciobit.dto;

import com.viciobit.model.Rol;
import jakarta.validation.constraints.NotNull;

public class CambiarRolDto {

    @NotNull(message = "El rol es obligatorio")
    private Rol rol;

    public CambiarRolDto() {}

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
}