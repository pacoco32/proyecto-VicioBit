package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.EstadoPedido;

public class CambiarEstadoDto {

    @Schema(description = "Estado del pedido", example = "PAGADO")
    private EstadoPedido estado;

    public CambiarEstadoDto() {}

    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }
}