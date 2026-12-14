package com.viciobit.controller;

import com.viciobit.service.EstadisticasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/admin/estadisticas")
public class EstadisticasController {

    @Autowired
    private EstadisticasService estadisticasService;

    //required = false, porque las fechas son opcionales, si no se dan, se calculan la de los ultimos 30 dias
    @GetMapping
    public ResponseEntity<?> obtenerEstadisticas(@RequestParam(required = false) LocalDate desde,
                                                 @RequestParam(required = false) LocalDate hasta) {

        return ResponseEntity.ok(estadisticasService.obtenerEstadisticas(desde, hasta));
    }
}