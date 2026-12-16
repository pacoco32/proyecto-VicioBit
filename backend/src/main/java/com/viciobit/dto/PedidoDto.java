package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.EstadoPedido;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PedidoDto {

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
    @Schema(description = "Dirección de envío", example = "Calle Real 1, Granada")
    private String direccionEnvio;
    @Schema(description = "Subtotal en euros", example = "119.98")
    private BigDecimal subtotal;
    @Schema(description = "Gastos de envío en euros", example = "0.00")
    private BigDecimal gastosEnvio;
    @Schema(description = "Importe total en euros", example = "119.98")
    private BigDecimal total;
    @Schema(description = "Líneas incluidas")
    private List<LineaPedidoDto> lineas = new ArrayList<>();

    public PedidoDto() {}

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

    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public BigDecimal getGastosEnvio() { return gastosEnvio; }
    public void setGastosEnvio(BigDecimal gastosEnvio) { this.gastosEnvio = gastosEnvio; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public List<LineaPedidoDto> getLineas() { return lineas; }
    public void setLineas(List<LineaPedidoDto> lineas) { this.lineas = lineas; }
}