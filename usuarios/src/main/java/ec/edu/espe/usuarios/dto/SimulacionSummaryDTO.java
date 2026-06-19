package ec.edu.espe.usuarios.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulacionSummaryDTO {

    private UUID id;

    @JsonProperty("usuario_id")
    private UUID usuarioId;

    @JsonProperty("fecha_simulacion")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'")
    private LocalDateTime fechaSimulacion;

    @JsonProperty("capital_disponible")
    private BigDecimal capitalDisponible;

    @JsonProperty("ganancia_total")
    private BigDecimal gananciaTotal;

    @JsonProperty("cantidad_productos")
    private Integer cantidadProductos;

    @JsonProperty("retorno_porcentaje")
    private BigDecimal retornoPorcentaje;
}
