package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public class StockDto {

    @NotNull(message = "La cantidad es obligatoria")
    @Schema(description = "Variación de stock: positiva para sumar y negativa para restar", example = "-2")
    private Integer cantidad;

    public StockDto() {}

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}