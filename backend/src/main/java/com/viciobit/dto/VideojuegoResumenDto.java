package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.Plataforma;

import java.math.BigDecimal;

public class VideojuegoResumenDto {

    @Schema(description = "Identificador", example = "1")
    private Long id;
    @Schema(description = "Nombre del videojuego", example = "The Legend of Zelda: Tears of the Kingdom")
    private String nombre;
    @Schema(description = "Precio en euros", example = "59.99")
    private BigDecimal precio;
    @Schema(description = "URL de la imagen", example = "https://example.com/zelda.jpg")
    private String imagenUrl;
    @Schema(description = "Nombre del género", example = "Aventura")
    private String generoNombre;
    @Schema(description = "Plataforma", example = "SWITCH")
    private Plataforma plataforma;
    @Schema(description = "Indica si hay stock", example = "true")
    private boolean disponible;     // true si hay stock

    public VideojuegoResumenDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public String getGeneroNombre() { return generoNombre; }
    public void setGeneroNombre(String generoNombre) { this.generoNombre = generoNombre; }

    public Plataforma getPlataforma() { return plataforma; }
    public void setPlataforma(Plataforma plataforma) { this.plataforma = plataforma; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}