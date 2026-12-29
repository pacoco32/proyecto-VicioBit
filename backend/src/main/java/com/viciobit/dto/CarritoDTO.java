package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CarritoDTO {

    @Schema(description = "Líneas incluidas")
    private List<LineaCarritoDTO> lineas = new ArrayList<>();
    @Schema(description = "Número de artículos", example = "2")
    private Integer numeroArticulos;
    @Schema(description = "Subtotal en euros", example = "119.98")
    private BigDecimal subtotal;
    @Schema(description = "Gastos de envío en euros", example = "0.00")
    private BigDecimal gastosEnvio;
    @Schema(description = "Importe total en euros", example = "119.98")
    private BigDecimal total;
    @Schema(description = "Importe restante para envío gratuito", example = "0.00")
    private BigDecimal importeParaEnvioGratis;
    @Schema(description = "Avisos del carrito", example = "[]")
    private List<String> avisos = new ArrayList<>();

    public CarritoDTO() {}

    public List<LineaCarritoDTO> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaCarritoDTO> lineas) {
        this.lineas = lineas;
    }

    public Integer getNumeroArticulos() {
        return numeroArticulos;
    }

    public void setNumeroArticulos(Integer numeroArticulos) {
        this.numeroArticulos = numeroArticulos;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getGastosEnvio() {
        return gastosEnvio;
    }

    public void setGastosEnvio(BigDecimal gastosEnvio) {
        this.gastosEnvio = gastosEnvio;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getImporteParaEnvioGratis() {
        return importeParaEnvioGratis;
    }

    public void setImporteParaEnvioGratis(BigDecimal importeParaEnvioGratis) {
        this.importeParaEnvioGratis = importeParaEnvioGratis;
    }

    public List<String> getAvisos() {
        return avisos;
    }

    public void setAvisos(List<String> avisos) {
        this.avisos = avisos;
    }
}
