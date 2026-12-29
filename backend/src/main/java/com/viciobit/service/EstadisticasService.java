package com.viciobit.service;

import com.viciobit.dto.EstadisticasDto;
import com.viciobit.dto.PedidosPorEstadoDto;
import com.viciobit.exception.DatosInvalidosException;
import com.viciobit.model.EstadoPedido;
import com.viciobit.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class EstadisticasService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public EstadisticasDto obtenerEstadisticas(LocalDate desde, LocalDate hasta) {

        //Fechas por defecto
        if(hasta == null) {
            hasta = LocalDate.now();
        }

        if(desde == null) {
            desde = hasta.minusDays(29);
        }

        //Validamos las fechas
        if(desde.isAfter(hasta)) {
            throw new DatosInvalidosException("Rango de fechas incorrecto");
        }

        //Total de ventas
        BigDecimal total = pedidoRepository.calcularTotalVentas(desde, hasta);

        if(total == null) {
            total = BigDecimal.ZERO;
        }

        //Número de pedidos
        Long numero = pedidoRepository.contarPedidos(desde, hasta);

        //Ticket medio
        BigDecimal ticket = BigDecimal.ZERO;

        if(numero > 0) {
            ticket = total.divide(BigDecimal.valueOf(numero), 2, RoundingMode.HALF_UP);
        }

        //Pedidos por estado, JSON como pide el profesor
        Map<EstadoPedido, Long> estados = new HashMap<>();

        //Inicializamos todos los estados a cero
        for(EstadoPedido estado : EstadoPedido.values()) {
            estados.put(estado, 0L);
        }

        //Asignamos la cantidad de pedidos a cada estado
        for(PedidosPorEstadoDto pedido : pedidoRepository.contarPedidosPorEstado(desde, hasta)) {
            estados.put(pedido.getEstado(), pedido.getCantidad());
        }

        return crearEstadisticasDto(total, numero, ticket, estados, desde, hasta);
    }

    //Creamos y devolvemos el DTO de estadísticas
    private EstadisticasDto crearEstadisticasDto(
                                                    BigDecimal total,
                                                    Long numero,
                                                    BigDecimal ticket,
                                                    Map<EstadoPedido, Long> estados,
                                                    LocalDate desde,
                                                    LocalDate hasta) {

                    return new EstadisticasDto(
                                                total,
                                                numero,
                                                ticket,
                                                estados,
                                                pedidoRepository.ventasPorCategoria(desde, hasta),
                                                pedidoRepository.productosMasVendidos(desde, hasta)
                    );
                }
}