package ec.edu.espe.usuarios.services;

import ec.edu.espe.usuarios.dto.SimulacionRequestDTO;
import ec.edu.espe.usuarios.dto.SimulacionResponseDTO;
import ec.edu.espe.usuarios.dto.SimulacionSummaryDTO;

import java.util.List;
import java.util.UUID;

public interface SimulacionService {
    SimulacionResponseDTO realizarSimulacion(SimulacionRequestDTO request);
    List<SimulacionSummaryDTO> getSimulacionesByUsuario(UUID usuarioId);
}
