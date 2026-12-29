package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import com.viciobit.dto.CambiarRolDto;
import com.viciobit.dto.UsuarioDto;
import com.viciobit.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/usuarios")
@Tag(name = "Administración de usuarios", description = "Consulta de usuarios y gestión de roles")
public class UsuarioAdminController {

    private final UsuarioService usuarioService;

    public UsuarioAdminController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @Operation(summary = "Listar usuarios", description = "Devuelve los usuarios registrados")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = UsuarioDto.class))))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    public ResponseEntity<List<UsuarioDto>> listar() {
        return ResponseEntity.ok(usuarioService.listar());
    }

    @PutMapping("/{id}/rol")
    @Operation(summary = "Cambiar rol", description = "Actualiza el rol almacenado de un usuario")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    @ApiResponse(responseCode = "403", description = "Permisos de administrador necesarios",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Recurso no encontrado",
            content = @Content)
    public ResponseEntity<UsuarioDto> cambiarRol(@PathVariable Long id,
                                                 @Valid @RequestBody CambiarRolDto entrada) {
        return ResponseEntity.ok(usuarioService.cambiarRol(id, entrada));
    }
}