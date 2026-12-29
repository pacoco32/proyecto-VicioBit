package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import com.viciobit.dto.CambiarEstadoDto;
import com.viciobit.dto.PedidoDto;
import com.viciobit.dto.PedidoResumenDto;
import com.viciobit.model.EstadoPedido;
import com.viciobit.service.PedidoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/pedidos")
@Tag(name = "Administración de pedidos", description = "Consulta y gestión de pedidos")
public class PedidoAdminController {

    private final PedidoService pedidoService;

    public PedidoAdminController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    @Operation(summary = "Listar pedidos", description = "Consulta pedidos con filtros opcionales de estado, fechas y correo")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = PedidoResumenDto.class))))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    public ResponseEntity<List<PedidoResumenDto>> listarTodos(
            @RequestParam(required = false) EstadoPedido estado,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam(required = false) String email) {
        return ResponseEntity.ok(pedidoService.listarTodos(estado, desde, hasta, email));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar pedido por ID", description = "Consulta cualquier pedido por su identificador")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PedidoDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<PedidoDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.obtenerCualquiera(id));
    }

    @PutMapping("/{id}/estado")
    @Operation(summary = "Cambiar estado", description = "Actualiza el estado de un pedido si la transición está permitida")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PedidoDto.class)))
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
    public ResponseEntity<PedidoDto> cambiarEstado(@PathVariable Long id, @RequestBody CambiarEstadoDto entrada) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, entrada));
    }
}