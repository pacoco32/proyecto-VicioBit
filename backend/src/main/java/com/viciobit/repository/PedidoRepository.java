package com.viciobit.repository;

import com.viciobit.dto.PedidosPorEstadoDto;
import com.viciobit.dto.ProductoMasVendidoDto;
import com.viciobit.dto.VentasPorCategoriaDto;
import com.viciobit.model.EstadoPedido;
import com.viciobit.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByUsuarioIdOrderByFechaDescIdDesc(Long usuarioId);

    List<Pedido> findByUsuarioIdAndEstadoOrderByFechaDescIdDesc(Long usuarioId, EstadoPedido estado);

    Optional<Pedido> findByIdAndUsuarioId(Long id, Long usuarioId);

    //Estadísticas de ventas - para sacar el importe total de los pedidos no cancelados
    @Query("SELECT SUM(p.total) FROM Pedido p " +
            "WHERE p.fecha BETWEEN :desde AND :hasta " +
            "AND p.estado != com.viciobit.model.EstadoPedido.CANCELADO")
    BigDecimal calcularTotalVentas(@Param("desde") LocalDate desde,
                                   @Param("hasta") LocalDate hasta);

    //Estadísticas de ventas - para sacar el numero de pedidos no cancelados
    @Query("SELECT COUNT(p) FROM Pedido p " +
            "WHERE p.fecha BETWEEN :desde AND :hasta " +
            "AND p.estado != com.viciobit.model.EstadoPedido.CANCELADO")
    Long contarPedidos(@Param("desde") LocalDate desde,
                       @Param("hasta") LocalDate hasta);

    //Estadísticas de ventas - para sacar el numero de pedidos agrupados por estado
    @Query("SELECT new com.viciobit.dto.PedidosPorEstadoDto(p.estado, COUNT(p)) " +
            "FROM Pedido p " +
            "WHERE p.fecha BETWEEN :desde AND :hasta " +
            "GROUP BY p.estado")
    List<PedidosPorEstadoDto> contarPedidosPorEstado(@Param("desde") LocalDate desde,
                                                     @Param("hasta") LocalDate hasta);

    //Estadísticas de ventas - para sacar unidades e importe vendido por género
    @Query("SELECT new com.viciobit.dto.VentasPorCategoriaDto(" +
            "l.videojuego.genero.nombre, SUM(l.cantidad), SUM(l.subtotal)) " +
            "FROM LineaPedido l " +
            "WHERE l.pedido.fecha BETWEEN :desde AND :hasta " +
            "AND l.pedido.estado != com.viciobit.model.EstadoPedido.CANCELADO " +
            "GROUP BY l.videojuego.genero.nombre")
    List<VentasPorCategoriaDto> ventasPorCategoria(@Param("desde") LocalDate desde,
                                                   @Param("hasta") LocalDate hasta);

    //Estadísticas de ventas - para sacar los 5 videojuegos más vendidos
    @Query("SELECT new com.viciobit.dto.ProductoMasVendidoDto(" +
            "l.videojuego.sku, l.videojuego.nombre, SUM(l.cantidad), SUM(l.subtotal)) " +
            "FROM LineaPedido l " +
            "WHERE l.pedido.fecha BETWEEN :desde AND :hasta " +
            "AND l.pedido.estado != com.viciobit.model.EstadoPedido.CANCELADO " +
            "GROUP BY l.videojuego.id, l.videojuego.sku, l.videojuego.nombre " +
            "ORDER BY SUM(l.cantidad) DESC LIMIT 5")
    List<ProductoMasVendidoDto> productosMasVendidos(@Param("desde") LocalDate desde,
                                                     @Param("hasta") LocalDate hasta);
}