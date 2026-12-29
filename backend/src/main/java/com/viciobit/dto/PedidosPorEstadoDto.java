package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.EstadoPedido;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidosPorEstadoDto {

    @Schema(description = "Estado del pedido", example = "PENDIENTE")
    private EstadoPedido estado;
    @Schema(description = "Número de pedidos en este estado", example = "1")
    private Long cantidad;
}