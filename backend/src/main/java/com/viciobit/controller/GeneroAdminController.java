package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import com.viciobit.dto.GeneroCrearDTO;
import com.viciobit.dto.GeneroDTO;
import com.viciobit.service.GeneroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//Opciones de administrador
@RestController
@RequestMapping("/api/admin/generos")
@Tag(name = "Administración de géneros", description = "Gestión de géneros")
public class GeneroAdminController {

    private final GeneroService generoService;

    public GeneroAdminController(GeneroService generoService) {
        this.generoService = generoService;
    }

    //GET - Listar géneros
    @GetMapping
    @Operation(summary = "Listar géneros", description = "Consulta todos los géneros")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = GeneroDTO.class))))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    public ResponseEntity<?> listarAdminGeneros() {
        return ResponseEntity.ok(generoService.listarGeneros());
    }

    //POST - Crear género
    @PostMapping
    @Operation(summary = "Crear género", description = "Registra un nuevo género")
    @ApiResponse(responseCode = "201", description = "Recurso creado correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = GeneroDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "409", description = "Conflicto con las reglas de negocio",
            content = @Content)
    public ResponseEntity<?> crearGenero(@Valid @RequestBody GeneroCrearDTO generoCrearDTO) {
        GeneroDTO genero = generoService.crearGenero(generoCrearDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(genero);
    }

    //PUT - Modificar género
    @PutMapping("/{id}")
    @Operation(summary = "Modificar género", description = "Actualiza un género existente")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = GeneroDTO.class)))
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
    public ResponseEntity<?> modificarGenero(
            @PathVariable Long id,
            @Valid @RequestBody GeneroCrearDTO generoCrearDTO) {

        GeneroDTO genero = generoService.modificarGenero(id, generoCrearDTO);

        return ResponseEntity.ok(genero);
    }

    //DELETE - Eliminar género
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar género", description = "Elimina un género sin videojuegos asociados")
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
    @ApiResponse(responseCode = "409", description = "Conflicto con las reglas de negocio",
            content = @Content)
    public ResponseEntity<?> borrarGenero(@PathVariable Long id) {
        generoService.eliminarGenero(id);

        return ResponseEntity.noContent().build();
    }
}
