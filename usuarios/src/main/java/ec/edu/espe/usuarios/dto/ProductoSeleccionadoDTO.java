package ec.edu.espe.usuarios.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoSeleccionadoDTO {

    private String nombre;
    private BigDecimal precio;

    @JsonProperty("porcentaje_ganancia")
    private BigDecimal porcentajeGanancia;

    @JsonProperty("ganancia_esperada")
    private BigDecimal gananciaEsperada;
}
