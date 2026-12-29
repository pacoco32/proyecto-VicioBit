package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
public class LineaCarritoCrearDTO {

    @Schema(description = "Identificador del videojuego", example = "1")
    private Long videojuegoId;
    @Schema(description = "Número de unidades", example = "2")
    private Integer cantidad;

    public LineaCarritoCrearDTO() {}

    public Long getVideojuegoId() {
        return videojuegoId;
    }

    public void setVideojuegoId(Long videojuegoId) {
        this.videojuegoId = videojuegoId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}
