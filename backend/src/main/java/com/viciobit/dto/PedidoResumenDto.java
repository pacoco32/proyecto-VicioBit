package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.EstadoPedido;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PedidoResumenDto {

    @Schema(description = "Identificador", example = "1")
    private Long id;
    @Schema(description = "Código del pedido", example = "PED-2026-0001")
    private String codigo;
    @Schema(description = "Correo del usuario", example = "cliente@viciobit.com")
    private String usuarioEmail;
    @Schema(description = "Fecha del pedido", example = "2026-12-14")
    private LocalDate fecha;
    @Schema(description = "Estado del pedido", example = "PENDIENTE")
    private EstadoPedido estado;
    @Schema(description = "Importe total en euros", example = "119.98")
    private BigDecimal total;

    public PedidoResumenDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getUsuarioEmail() { return usuarioEmail; }
    public void setUsuarioEmail(String usuarioEmail) { this.usuarioEmail = usuarioEmail; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}