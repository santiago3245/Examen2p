package com.andesfin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionResponseDTO {
    private UUID id;
    private UUID usuario_id;
    private LocalDateTime fecha_simulacion;
    private BigDecimal capital_disponible;
    private List<ProductoSeleccionadoDTO> productos_seleccionados;
    private BigDecimal costo_total;
    private BigDecimal capital_restante;
    private BigDecimal ganancia_total;
    private BigDecimal retorno_total_porcentaje;
    private BigDecimal eficiencia_capital;
    private String mensaje;
}
