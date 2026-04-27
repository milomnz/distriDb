package com.camilo.camila.distridb.controller;

import com.camilo.camila.distridb.dto.ResultadoDTO;
import com.camilo.camila.distridb.dto.SolicitudDTO;
import com.camilo.camila.distridb.model.Operacion;
import com.camilo.camila.distridb.service.CalculadoraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @PostMapping("/calcular")
    public ResponseEntity<?> calcular(@RequestBody SolicitudDTO solicitud) {
        try {
            ResultadoDTO resultado = calculadoraService.calcular(solicitud);
            return ResponseEntity.ok(resultado);
        } catch (ArithmeticException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error interno: " + e.getMessage());
        }
    }

    @GetMapping("/consolidado")
    public ResponseEntity<?> consolidado() {
        try {
            List<Operacion> historial = calculadoraService.obtenerConsolidado();
            return ResponseEntity.ok(historial);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al obtener consolidado: " + e.getMessage());
        }
    }
}