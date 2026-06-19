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
public class ProductoSeleccionadoDTO {
    private String nombre;
    private BigDecimal precio;
    private BigDecimal porcentaje_ganancia;
    private BigDecimal ganancia_esperada;
}
