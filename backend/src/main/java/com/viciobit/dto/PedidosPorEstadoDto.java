package com.viciobit.dto;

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

    private EstadoPedido estado;
    private Long cantidad;
}