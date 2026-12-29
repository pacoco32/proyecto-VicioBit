package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.Plataforma;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VideojuegoDetalleDto {

    @Schema(description = "Identificador", example = "1")
    private Long id;
    @Schema(description = "Código SKU", example = "SW-001")
    private String sku;
    @Schema(description = "Nombre del videojuego", example = "The Legend of Zelda: Tears of the Kingdom")
    private String nombre;
    @Schema(description = "Descripción", example = "Videojuego de aventura")
    private String descripcion;
    @Schema(description = "Precio en euros", example = "59.99")
    private BigDecimal precio;
    @Schema(description = "Unidades en stock", example = "15")
    private Integer stock;
    @Schema(description = "URL de la imagen", example = "https://example.com/zelda.jpg")
    private String imagenUrl;
    @Schema(description = "Indica si está activo", example = "true")
    private boolean activo;
    @Schema(description = "Indica si está destacado", example = "true")
    private boolean destacado;
    @Schema(description = "Fecha de alta", example = "2026-12-14")
    private LocalDate fechaAlta;
    @Schema(description = "Identificador del género", example = "1")
    private Long generoId;
    @Schema(description = "Nombre del género", example = "Aventura")
    private String generoNombre;
    @Schema(description = "Plataforma", example = "SWITCH")
    private Plataforma plataforma;
    @Schema(description = "Clasificación PEGI", example = "12")
    private Integer pegi;

    public VideojuegoDetalleDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public boolean isDestacado() { return destacado; }
    public void setDestacado(boolean destacado) { this.destacado = destacado; }

    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }

    public Long getGeneroId() { return generoId; }
    public void setGeneroId(Long generoId) { this.generoId = generoId; }

    public String getGeneroNombre() { return generoNombre; }
    public void setGeneroNombre(String generoNombre) { this.generoNombre = generoNombre; }

    public Plataforma getPlataforma() { return plataforma; }
    public void setPlataforma(Plataforma plataforma) { this.plataforma = plataforma; }

    public Integer getPegi() { return pegi; }
    public void setPegi(Integer pegi) { this.pegi = pegi; }
}