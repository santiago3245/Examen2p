package com.andesfin.service;

import com.andesfin.dto.SimulacionRequestDTO;
import com.andesfin.dto.SimulacionResponseDTO;

import java.util.List;
import java.util.UUID;

public interface SimulacionService {
    SimulacionResponseDTO realizarSimulacion(SimulacionRequestDTO request);
    List<SimulacionResponseDTO> obtenerSimulacionesPorUsuario(UUID usuarioId);
    SimulacionResponseDTO obtenerSimulacion(UUID simulacionId);
}
