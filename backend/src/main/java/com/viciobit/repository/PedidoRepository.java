package com.viciobit.repository;

import com.viciobit.model.EstadoPedido;
import com.viciobit.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByUsuarioIdOrderByFechaDescIdDesc(Long usuarioId);

    List<Pedido> findByUsuarioIdAndEstadoOrderByFechaDescIdDesc(Long usuarioId, EstadoPedido estado);

    Optional<Pedido> findByIdAndUsuarioId(Long id, Long usuarioId);
}