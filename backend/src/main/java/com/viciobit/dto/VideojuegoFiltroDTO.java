package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.Plataforma;
import com.viciobit.model.OrdenVideojuego;
import com.viciobit.model.Direccion;

import java.math.BigDecimal;

public class VideojuegoFiltroDTO {

    @Schema(description = "Identificador del género", example = "1")
    private Long generoId;
    @Schema(description = "Texto de búsqueda", example = "Zelda")
    private String q; //Buscar por nombre o descripción
    @Schema(description = "Precio mínimo", example = "20.00")
    private BigDecimal precioMin;
    @Schema(description = "Precio máximo", example = "60.00")
    private BigDecimal precioMax;
    @Schema(description = "Filtrar por disponibilidad", example = "true")
    private Boolean soloDisponibles;
    @Schema(description = "Plataforma", example = "SWITCH")
    private Plataforma plataforma;
    @Schema(description = "Criterio de ordenación", example = "PRECIO")
    private OrdenVideojuego orden;
    @Schema(description = "Dirección de ordenación", example = "ASC")
    private Direccion direccion;

    public VideojuegoFiltroDTO() {}

    public Long getGeneroId() {
        return generoId;
    }

    public void setGeneroId(Long generoId) {
        this.generoId = generoId;
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }

    public BigDecimal getPrecioMin() {
        return precioMin;
    }

    public void setPrecioMin(BigDecimal precioMin) {
        this.precioMin = precioMin;
    }

    public BigDecimal getPrecioMax() {
        return precioMax;
    }

    public void setPrecioMax(BigDecimal precioMax) {
        this.precioMax = precioMax;
    }

    public Boolean getSoloDisponibles() {
        return soloDisponibles;
    }

    public void setSoloDisponibles(Boolean soloDisponibles) {
        this.soloDisponibles = soloDisponibles;
    }

    public Plataforma getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(Plataforma plataforma) {
        this.plataforma = plataforma;
    }

    public OrdenVideojuego getOrden() {
        return orden;
    }

    public void setOrden(OrdenVideojuego orden) {
        this.orden = orden;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
}