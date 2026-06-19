package com.andesfin.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionRequestDTO {

    @NotNull(message = "El usuario_id no puede ser nulo")
    private UUID usuario_id;

    @NotNull(message = "El capital_disponible no puede ser nulo")
    @DecimalMin(value = "0.0", inclusive = false, message = "El capital debe ser mayor a 0")
    private BigDecimal capital_disponible;

    @NotEmpty(message = "La lista de productos no puede estar vacía")
    @Valid
    private List<ProductoDinamicoDTO> productos;
}
