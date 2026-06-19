package com.andesfin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseDTO {
    private String error;
    private String detalle;
    private BigDecimal capital_disponible;
    private BigDecimal producto_mas_barato;
    private BigDecimal diferencia_necesaria;
    private String recomendacion;
}
