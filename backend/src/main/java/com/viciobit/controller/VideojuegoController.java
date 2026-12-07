package com.viciobit.controller;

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
public class VideojuegoController {

    private final VideojuegoService videojuegoService;

    public VideojuegoController(VideojuegoService videojuegoService) {
        this.videojuegoService = videojuegoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideojuegoDetalleDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(videojuegoService.obtenerActivo(id));
    }

    @GetMapping("/destacados")
    public ResponseEntity<List<VideojuegoResumenDto>> listarDestacados() {
        return ResponseEntity.ok(videojuegoService.listarDestacados());
    }

    //Aplicar filtros para búsqueda
    @GetMapping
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
    public ResponseEntity<VideojuegoDetalleDto> buscarPorSku(
            @PathVariable String sku) {

        return ResponseEntity.ok(videojuegoService.buscarPorSku(sku));
    }
}