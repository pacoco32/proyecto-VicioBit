package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.dto.CarritoDTO;
import com.viciobit.dto.LineaCarritoCrearDTO;
import com.viciobit.service.CarritoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
@Tag(name = "Carrito", description = "Gestión del carrito del usuario autenticado")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    //Consultar el carrito
    @GetMapping
    @Operation(summary = "Consultar carrito", description = "Devuelve el carrito actual")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarritoDTO.class)))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    public ResponseEntity<CarritoDTO> obtenerCarrito() {
        return ResponseEntity.ok(carritoService.obtenerCarrito());
    }

    //Añadir un videojuego al carrito
    @PostMapping("/lineas")
    @Operation(summary = "Añadir videojuego", description = "Añade unidades de un videojuego al carrito")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarritoDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    @ApiResponse(responseCode = "409", description = "Conflicto con las reglas de negocio",
            content = @Content)
    public ResponseEntity<CarritoDTO> agregarLinea(@RequestBody LineaCarritoCrearDTO entrada) {

        return ResponseEntity.ok(carritoService.agregarLinea(entrada));
    }

    //Modificar la cantidad de un videojuego
    @PutMapping("/lineas/{videojuegoId}")
    @Operation(summary = "Modificar cantidad", description = "Actualiza la cantidad de una línea del carrito")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarritoDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    @ApiResponse(responseCode = "409", description = "Conflicto con las reglas de negocio",
            content = @Content)
    public ResponseEntity<CarritoDTO> modificarCantidad(
                                    @PathVariable Long videojuegoId,
                                    @RequestBody LineaCarritoCrearDTO entrada) {

        return ResponseEntity.ok(carritoService.modificarCantidad(videojuegoId, entrada.getCantidad()));
    }

    //Eliminar un videojuego del carrito
    @DeleteMapping("/lineas/{videojuegoId}")
    @Operation(summary = "Eliminar línea", description = "Elimina un videojuego del carrito")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarritoDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<CarritoDTO> eliminarLinea(@PathVariable Long videojuegoId) {

        return ResponseEntity.ok(carritoService.eliminarLinea(videojuegoId));
    }

    //Vaciar el carrito
    @DeleteMapping
    @Operation(summary = "Vaciar carrito", description = "Elimina todas las líneas del carrito")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CarritoDTO.class)))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    public ResponseEntity<CarritoDTO> vaciarCarrito() {
        return ResponseEntity.ok(carritoService.vaciarCarrito());
    }
}
