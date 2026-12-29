package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.Plataforma;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class VideojuegoCrearDto {

    @NotBlank(message = "El SKU es obligatorio")
    @Size(max = 50, message = "El SKU no puede superar los 50 caracteres")
    @Schema(description = "Código SKU", example = "SW-001")
    private String sku;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre no puede superar los 150 caracteres")
    @Schema(description = "Nombre del videojuego", example = "The Legend of Zelda: Tears of the Kingdom")
    private String nombre;

    @Size(max = 1000, message = "La descripción no puede superar los 1000 caracteres")
    @Schema(description = "Descripción", example = "Videojuego de aventura")
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor que 0")
    @Digits(integer = 8, fraction = 2, message = "El precio debe tener como máximo 8 dígitos enteros y 2 decimales")
    @Schema(description = "Precio en euros", example = "59.99")
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @PositiveOrZero(message = "El stock no puede ser negativo")
    @Schema(description = "Unidades en stock", example = "15")
    private Integer stock;

    @Size(max = 1000, message = "La URL de la imagen no puede superar los 1000 caracteres")
    @Schema(description = "URL de la imagen", example = "https://example.com/zelda.jpg")
    private String imagenUrl;

    @Schema(description = "Indica si está destacado", example = "true")
    private boolean destacado;

    @NotNull(message = "El género es obligatorio")
    @Schema(description = "Identificador del género", example = "1")
    private Long generoId;

    @NotNull(message = "La plataforma es obligatoria")
    @Schema(description = "Plataforma", example = "SWITCH")
    private Plataforma plataforma;

    @NotNull(message = "El PEGI es obligatorio")
    @Schema(description = "Clasificación PEGI", example = "12")
    private Integer pegi;

    public VideojuegoCrearDto() {}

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

    public boolean isDestacado() { return destacado; }
    public void setDestacado(boolean destacado) { this.destacado = destacado; }

    public Long getGeneroId() { return generoId; }
    public void setGeneroId(Long generoId) { this.generoId = generoId; }

    public Plataforma getPlataforma() { return plataforma; }
    public void setPlataforma(Plataforma plataforma) { this.plataforma = plataforma; }

    public Integer getPegi() { return pegi; }
    public void setPegi(Integer pegi) { this.pegi = pegi; }
}
