package com.viciobit.dto;

import com.viciobit.model.EstadoPedido;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstadisticasDto {

    private BigDecimal totalVentas;
    private Long numeroPedidos;
    private BigDecimal ticketMedio;
    //Utilizamos Map para asociar cada estado del pedido con su cantidad
    //y respetar el formato de JSON pedido por el profesor
    private Map<EstadoPedido, Long> pedidosPorEstado;
    private List<VentasPorCategoriaDto> ventasPorCategoria;
    private List<ProductoMasVendidoDto> productosMasVendidos;
}