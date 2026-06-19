package com.andesfin.controller;

import com.andesfin.dto.SimulacionRequestDTO;
import com.andesfin.dto.SimulacionResponseDTO;
import com.andesfin.service.SimulacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/simulaciones")
@RequiredArgsConstructor
public class SimulacionController {

    private final SimulacionService simulacionService;

    @PostMapping
    public ResponseEntity<SimulacionResponseDTO> realizarSimulacion(
            @Valid @RequestBody SimulacionRequestDTO request) {
        log.info("POST /simulaciones - Realizando simulación para usuario: {}", request.getUsuario_id());
        SimulacionResponseDTO respuesta = simulacionService.realizarSimulacion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<SimulacionResponseDTO>> obtenerSimulacionesPorUsuario(
            @PathVariable UUID usuarioId) {
        log.info("GET /simulaciones/{} - Obteniendo simulaciones del usuario", usuarioId);
        List<SimulacionResponseDTO> simulaciones = simulacionService.obtenerSimulacionesPorUsuario(usuarioId);
        return ResponseEntity.ok(simulaciones);
    }

    @GetMapping("/detalle/{simulacionId}")
    public ResponseEntity<SimulacionResponseDTO> obtenerSimulacion(
            @PathVariable UUID simulacionId) {
        log.info("GET /simulaciones/detalle/{} - Obteniendo detalles de simulación", simulacionId);
        SimulacionResponseDTO simulacion = simulacionService.obtenerSimulacion(simulacionId);
        return ResponseEntity.ok(simulacion);
    }
}
