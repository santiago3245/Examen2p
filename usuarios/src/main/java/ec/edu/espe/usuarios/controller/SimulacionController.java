package ec.edu.espe.usuarios.controller;

import ec.edu.espe.usuarios.dto.SimulacionRequestDTO;
import ec.edu.espe.usuarios.dto.SimulacionResponseDTO;
import ec.edu.espe.usuarios.dto.SimulacionSummaryDTO;
import ec.edu.espe.usuarios.services.SimulacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/simulaciones")
@RequiredArgsConstructor
public class SimulacionController {

    private final SimulacionService simulacionService;

    @PostMapping
    public ResponseEntity<SimulacionResponseDTO> realizarSimulacion(@Valid @RequestBody SimulacionRequestDTO request) {
        SimulacionResponseDTO response = simulacionService.realizarSimulacion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<SimulacionSummaryDTO>> getSimulacionesByUsuario(@PathVariable UUID usuarioId) {
        return ResponseEntity.ok(simulacionService.getSimulacionesByUsuario(usuarioId));
    }
}

