package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
public class ConfirmarPedidoDto {

    @Schema(description = "Dirección de envío; si no se indica, se utiliza la del perfil cuando existe", example = "Calle Real 1, Granada")
    private String direccionEnvio;

    public ConfirmarPedidoDto() {}

    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }
}