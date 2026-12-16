package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import com.viciobit.dto.GeneroDTO;
import com.viciobit.dto.VideojuegoResumenDto;
import com.viciobit.service.GeneroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Opciones publicas
@RestController
@RequestMapping("/api/generos")
@Tag(name = "Géneros", description = "Consulta de géneros y sus videojuegos")
public class GeneroController {

    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    //GET - Listar géneros
    @GetMapping
    @Operation(summary = "Listar géneros", description = "Devuelve el listado de géneros disponibles")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = GeneroDTO.class))))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    public ResponseEntity<?> listarGeneros() {
        return ResponseEntity.ok(generoService.listarGeneros());
    }

    //GET - Búsqueda por ID
    @GetMapping("/{id}")
    @Operation(summary = "Consultar género por ID", description = "Devuelve los datos de un género a partir de su identificador")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = GeneroDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<?> consultarGenero(@PathVariable Long id) {
        return ResponseEntity.ok(generoService.buscarGeneroId(id));
    }

    //GET - Videojuegos de un género
    @GetMapping("/{id}/productos")
    @Operation(summary = "Consultar videojuegos de un género", description = "Devuelve los videojuegos activos asociados a un género")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = VideojuegoResumenDto.class))))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<List<VideojuegoResumenDto>> productosDeGenero(@PathVariable Long id) {
        return ResponseEntity.ok(generoService.listarVideojuegosDeGenero(id));
    }
}