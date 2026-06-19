package com.andesfin.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "simulacion", indexes = {
    @Index(name = "idx_usuario_id", columnList = "usuario_id"),
    @Index(name = "idx_fecha_simulacion", columnList = "fecha_simulacion")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(exclude = "productosSeleccionados")
@ToString(exclude = "productosSeleccionados")
public class Simulacion {

    @Id
    @UuidGenerator
    @Column(name = "id", columnDefinition = "BINARY(16)")
    private UUID id;

    @NotNull(message = "El usuario_id no puede ser nulo")
    @Column(name = "usuario_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID usuarioId;

    @CreationTimestamp
    @Column(name = "fecha_simulacion", nullable = false, updatable = false)
    private LocalDateTime fechaSimulacion;

    @NotNull(message = "El capital disponible no puede ser nulo")
    @DecimalMin(value = "0.0", inclusive = false, message = "El capital debe ser mayor a 0")
    @Column(name = "capital_disponible", nullable = false, precision = 10, scale = 2)
    private BigDecimal capitalDisponible;

    @NotNull(message = "La ganancia total no puede ser nula")
    @DecimalMin(value = "0.0", message = "La ganancia total debe ser mayor o igual a 0")
    @Column(name = "ganancia_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal gananciaTotal;

    @Column(name = "costo_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoTotal;

    @Column(name = "capital_restante", precision = 10, scale = 2)
    private BigDecimal capitalRestante;

    @Column(name = "retorno_total_porcentaje", precision = 5, scale = 2)
    private BigDecimal retornoTotalPorcentaje;

    @OneToMany(mappedBy = "simulacion", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private Set<SimulacionProducto> productosSeleccionados = new HashSet<>();

    @Column(name = "mensaje")
    private String mensaje;

    @Column(name = "eficiencia_capital", precision = 5, scale = 2)
    private BigDecimal eficienciaCapital;
}
