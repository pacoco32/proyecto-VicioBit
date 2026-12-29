package com.viciobit.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import com.viciobit.dto.UsuarioActualizarDto;
import com.viciobit.dto.UsuarioDto;
import com.viciobit.service.UsuarioActualService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "Consulta y modificación del perfil propio")
public class UsuarioController {

    private final UsuarioActualService usuarioActualService;

    public UsuarioController(UsuarioActualService usuarioActualService) {
        this.usuarioActualService = usuarioActualService;
    }

    @GetMapping("/me")
    @Operation(summary = "Consultar perfil", description = "Devuelve los datos del usuario autenticado")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioDto.class)))
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    public ResponseEntity<UsuarioDto> obtenerPerfil() {
        return ResponseEntity.ok(usuarioActualService.obtenerPerfil());
    }

    @PutMapping("/me")
    @Operation(summary = "Actualizar perfil", description = "Modifica el nombre y la dirección de envío del usuario autenticado")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = UsuarioDto.class)))
    @ApiResponse(responseCode = "400", description = "Datos o parámetros no válidos",
            content = @Content)
    @ApiResponse(responseCode = "401", description = "Token ausente, no válido o caducado",
            content = @Content)
    public ResponseEntity<UsuarioDto> actualizarPerfil(@Valid @RequestBody UsuarioActualizarDto entrada) {
        return ResponseEntity.ok(usuarioActualService.actualizarPerfil(entrada));
    }
}