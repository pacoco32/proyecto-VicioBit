package com.viciobit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentasPorCategoriaDto {

    @Schema(description = "Nombre del género", example = "Aventura")
    private String categoria;
    @Schema(description = "Unidades vendidas", example = "2")
    private Long unidades;
    @Schema(description = "Importe de ventas en euros", example = "119.98")
    private BigDecimal importe;
}