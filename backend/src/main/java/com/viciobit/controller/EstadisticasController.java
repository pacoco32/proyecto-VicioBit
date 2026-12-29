package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.dto.EstadisticasDto;
import com.viciobit.service.EstadisticasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/admin/estadisticas")
@Tag(name = "Estadísticas", description = "Estadísticas de ventas para administradores")
public class EstadisticasController {

    @Autowired
    private EstadisticasService estadisticasService;

    //required = false, porque las fechas son opcionales, si no se dan, se calculan la de los ultimos 30 dias
    @GetMapping
    @Operation(summary = "Consultar estadísticas", description = "Consulta las ventas por rango de fechas; por defecto, los últimos 30 días")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = EstadisticasDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    public ResponseEntity<?> obtenerEstadisticas(@RequestParam(required = false) LocalDate desde,
                                                 @RequestParam(required = false) LocalDate hasta) {

        return ResponseEntity.ok(estadisticasService.obtenerEstadisticas(desde, hasta));
    }
}