package com.viciobit.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoMasVendidoDto {

    private String sku;
    private String nombre;
    private Long unidades;
    private BigDecimal importe;
}