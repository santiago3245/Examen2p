package ec.edu.espe.usuarios.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionRequestDTO {

    @JsonProperty("usuario_id")
    @NotNull(message = "El usuario_id es obligatorio")
    private UUID usuarioId;

    @JsonProperty("capital_disponible")
    @NotNull(message = "El capital_disponible es obligatorio")
    @DecimalMin(value = "0.01", message = "El capital de simulación debe ser mayor a 0")
    private BigDecimal capitalDisponible;

    @NotEmpty(message = "La lista de productos no puede estar vacía")
    @Valid
    private List<ProductoInversionDTO> productos;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ProductoInversionDTO {
        
        @NotBlank(message = "El nombre del producto es obligatorio")
        private String nombre;

        @NotNull(message = "El precio del producto es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio del producto debe ser mayor a 0")
        private BigDecimal precio;

        @JsonProperty("porcentaje_ganancia")
        @NotNull(message = "El porcentaje de ganancia es obligatorio")
        @DecimalMin(value = "0.00", message = "El porcentaje de ganancia debe ser mayor o igual a 0")
        private BigDecimal porcentajeGanancia;
    }
}

