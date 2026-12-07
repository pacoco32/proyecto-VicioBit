package com.viciobit.dto;

import jakarta.validation.constraints.NotNull;

public class StockDto {

    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidad;

    public StockDto() {}

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}