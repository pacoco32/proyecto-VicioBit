package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public class LineaCarritoDTO {

    @Schema(description = "Datos resumidos del videojuego")
    private VideojuegoResumenDto videojuego;
    @Schema(description = "Número de unidades", example = "2")
    private Integer cantidad;
    @Schema(description = "Subtotal en euros", example = "119.98")
    private BigDecimal subtotal;

    public LineaCarritoDTO() {}

    public VideojuegoResumenDto getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(VideojuegoResumenDto videojuego) {
        this.videojuego = videojuego;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
