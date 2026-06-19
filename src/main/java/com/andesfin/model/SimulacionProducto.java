package com.andesfin.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "simulacion_producto", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"simulacion_id", "nombre"}, name = "uk_simulacion_producto_nombre")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "simulacion")
@EqualsAndHashCode(exclude = "simulacion")
public class SimulacionProducto {

    @Id
    @UuidGenerator
    @Column(name = "id", columnDefinition = "BINARY(16)")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simulacion_id", nullable = false)
    private Simulacion simulacion;

    @Column(name = "nombre", nullable = false, length = 255)
    private String nombre;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(name = "porcentaje_ganancia", nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeGanancia;

    @Column(name = "ganancia_esperada", nullable = false, precision = 10, scale = 2)
    private BigDecimal gananciaEsperada;

    @Column(name = "riesgo", precision = 3, scale = 1)
    private BigDecimal riesgo;

    @Column(name = "orden_seleccion")
    private Integer ordenSeleccion;
}
