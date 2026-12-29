package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import com.viciobit.dto.VideojuegoDetalleDto;
import com.viciobit.dto.VideojuegoFiltroDTO;
import com.viciobit.dto.VideojuegoResumenDto;
import com.viciobit.model.Plataforma;
import com.viciobit.model.OrdenVideojuego;
import com.viciobit.model.Direccion;
import com.viciobit.service.VideojuegoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Videojuegos", description = "Consulta del catálogo de videojuegos activos")
public class VideojuegoController {

    private final VideojuegoService videojuegoService;

    public VideojuegoController(VideojuegoService videojuegoService) {
        this.videojuegoService = videojuegoService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar videojuego por ID", description = "Devuelve los datos de un videojuego activo")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = VideojuegoDetalleDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<VideojuegoDetalleDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(videojuegoService.obtenerActivo(id));
    }

    @GetMapping("/destacados")
    @Operation(summary = "Listar destacados", description = "Devuelve los videojuegos activos destacados")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = VideojuegoResumenDto.class))))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    public ResponseEntity<List<VideojuegoResumenDto>> listarDestacados() {
        return ResponseEntity.ok(videojuegoService.listarDestacados());
    }

    //Aplicar filtros para búsqueda
    @GetMapping
    @Operation(summary = "Filtrar videojuegos", description = "Consulta el catálogo aplicando filtros y ordenación opcionales")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = VideojuegoResumenDto.class))))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    public ResponseEntity<List<VideojuegoResumenDto>> listar(
            @RequestParam(required = false) Long generoId,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) BigDecimal precioMin,
            @RequestParam(required = false) BigDecimal precioMax,
            @RequestParam(required = false) Boolean soloDisponibles,
            @RequestParam(required = false) Plataforma plataforma,
            @RequestParam(required = false) OrdenVideojuego orden,
            @RequestParam(required = false) Direccion direccion) {

        VideojuegoFiltroDTO filtros = new VideojuegoFiltroDTO();

        filtros.setGeneroId(generoId);
        filtros.setQ(q);
        filtros.setPrecioMin(precioMin);
        filtros.setPrecioMax(precioMax);
        filtros.setSoloDisponibles(soloDisponibles);
        filtros.setPlataforma(plataforma);
        filtros.setOrden(orden);
        filtros.setDireccion(direccion);

        return ResponseEntity.ok(videojuegoService.listarFiltrados(filtros));
    }

    @GetMapping("/sku/{sku}")
    @Operation(summary = "Consultar videojuego por SKU", description = "Busca un videojuego activo por su SKU")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = VideojuegoDetalleDto.class)))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<VideojuegoDetalleDto> buscarPorSku(
            @PathVariable String sku) {

        return ResponseEntity.ok(videojuegoService.buscarPorSku(sku));
    }
}