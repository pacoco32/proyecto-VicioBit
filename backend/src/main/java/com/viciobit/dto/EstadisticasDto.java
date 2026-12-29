package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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

    @Schema(description = "Importe de pedidos no cancelados", example = "194.95")
    private BigDecimal totalVentas;
    @Schema(description = "Número de pedidos no cancelados", example = "2")
    private Long numeroPedidos;
    @Schema(description = "Importe medio por pedido no cancelado", example = "97.48")
    private BigDecimal ticketMedio;
    //Utilizamos Map para asociar cada estado del pedido con su cantidad
    //y respetar el formato de JSON pedido por el profesor
    @Schema(description = "Número de pedidos por estado, incluidos los cancelados", example = "{\"PENDIENTE\":1,\"PAGADO\":1,\"ENVIADO\":0,\"ENTREGADO\":0,\"CANCELADO\":1}")
    private Map<EstadoPedido, Long> pedidosPorEstado;
    @Schema(description = "Ventas agrupadas por género")
    private List<VentasPorCategoriaDto> ventasPorCategoria;
    @Schema(description = "Hasta cinco videojuegos ordenados por unidades vendidas")
    private List<ProductoMasVendidoDto> productosMasVendidos;
}