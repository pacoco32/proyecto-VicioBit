package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public class LineaPedidoDto {

    @Schema(description = "Identificador del videojuego", example = "1")
    private Long videojuegoId;
    @Schema(description = "Nombre del videojuego", example = "The Legend of Zelda: Tears of the Kingdom")
    private String nombreVideojuego;
    @Schema(description = "Precio unitario en euros", example = "59.99")
    private BigDecimal precioUnitario;
    @Schema(description = "Número de unidades", example = "2")
    private Integer cantidad;
    @Schema(description = "Subtotal en euros", example = "119.98")
    private BigDecimal subtotal;

    public LineaPedidoDto() {}

    public Long getVideojuegoId() { return videojuegoId; }
    public void setVideojuegoId(Long videojuegoId) { this.videojuegoId = videojuegoId; }

    public String getNombreVideojuego() { return nombreVideojuego; }
    public void setNombreVideojuego(String nombreVideojuego) { this.nombreVideojuego = nombreVideojuego; }

    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}