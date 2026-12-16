package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import com.viciobit.dto.StockDto;
import com.viciobit.dto.VideojuegoCrearDto;
import com.viciobit.dto.VideojuegoDetalleDto;
import com.viciobit.service.VideojuegoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/productos")
@Tag(name = "Administración de videojuegos", description = "Gestión del catálogo y stock")
public class VideojuegoAdminController {

    private final VideojuegoService videojuegoService;

    public VideojuegoAdminController(VideojuegoService videojuegoService) {
        this.videojuegoService = videojuegoService;
    }

    @GetMapping
    @Operation(summary = "Listar todos los videojuegos", description = "Incluye videojuegos activos y retirados")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = VideojuegoDetalleDto.class))))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    public ResponseEntity<List<VideojuegoDetalleDto>> listarTodos() {
        return ResponseEntity.ok(videojuegoService.listarTodos());
    }

    @PostMapping
    @Operation(summary = "Crear videojuego", description = "Registra un videojuego en el catálogo")
    @ApiResponse(responseCode = "201", description = "Recurso creado correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = VideojuegoDetalleDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "409", description = "Conflicto con las reglas de negocio",
            content = @Content)
    public ResponseEntity<VideojuegoDetalleDto> crear(@Valid @RequestBody VideojuegoCrearDto entrada) {
        return ResponseEntity.status(HttpStatus.CREATED).body(videojuegoService.crear(entrada));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modificar videojuego", description = "Actualiza los datos de un videojuego")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = VideojuegoDetalleDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    @ApiResponse(responseCode = "409", description = "Conflicto con las reglas de negocio",
            content = @Content)
    public ResponseEntity<VideojuegoDetalleDto> modificar(@PathVariable Long id,
                                                          @Valid @RequestBody VideojuegoCrearDto entrada) {
        return ResponseEntity.ok(videojuegoService.modificar(id, entrada));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Retirar videojuego", description = "Marca un videojuego como inactivo")
    @ApiResponse(responseCode = "204", description = "Operación realizada sin contenido",
            content = @Content)
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<Void> retirar(@PathVariable Long id) {
        videojuegoService.retirar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/stock")
    @Operation(summary = "Cambiar stock", description = "Suma o resta unidades del stock actual")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = VideojuegoDetalleDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    @ApiResponse(responseCode = "409", description = "Conflicto con las reglas de negocio",
            content = @Content)
    public ResponseEntity<VideojuegoDetalleDto> cambiarStock(@PathVariable Long id,
                                                             @Valid @RequestBody StockDto entrada) {
        return ResponseEntity.ok(videojuegoService.cambiarStock(id, entrada));
    }

    @PutMapping("/{id}/reactivar")
    @Operation(summary = "Reactivar videojuego", description = "Marca un videojuego como activo")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = VideojuegoDetalleDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<VideojuegoDetalleDto> reactivar(@PathVariable Long id) {
        return ResponseEntity.ok(videojuegoService.reactivar(id));
    }

    @GetMapping("/stock-bajo")
    @Operation(summary = "Consultar stock bajo", description = "Lista videojuegos activos cuyo stock no supera el umbral")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = VideojuegoDetalleDto.class))))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    public ResponseEntity<List<VideojuegoDetalleDto>> listarStockBajo(@RequestParam int umbral) {

        return ResponseEntity.ok(videojuegoService.listarStockBajo(umbral));
    }
}