package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.model.Rol;

import java.time.LocalDate;

public class UsuarioDto {

    @Schema(description = "Identificador", example = "1")
    private Long id;
    @Schema(description = "Correo electrónico", example = "cliente@viciobit.com")
    private String email;
    @Schema(description = "Nombre del usuario", example = "Cliente de ejemplo")
    private String nombre;
    @Schema(description = "Dirección de envío", example = "Calle Real 1, Granada")
    private String direccionEnvio;
    @Schema(description = "Rol del usuario", example = "CLIENTE")
    private Rol rol;
    @Schema(description = "Fecha de alta", example = "2026-12-14")
    private LocalDate fechaAlta;

    public UsuarioDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }
}