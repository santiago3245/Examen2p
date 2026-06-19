package com.andesfin.service.impl;

import com.andesfin.dto.*;
import com.andesfin.exception.FondosInsuficientesException;
import com.andesfin.exception.ResourceNotFoundException;
import com.andesfin.model.Simulacion;
import com.andesfin.model.SimulacionProducto;
import com.andesfin.repository.SimulacionRepository;
import com.andesfin.service.SimulacionService;
import com.andesfin.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class SimulacionServiceImpl implements SimulacionService {

    private final SimulacionRepository simulacionRepository;
    private final UsuarioService usuarioService;

    @Override
    public SimulacionResponseDTO realizarSimulacion(SimulacionRequestDTO request) {
        log.info("Iniciando simulación para usuario: {}", request.getUsuario_id());
        
        // Validar que el usuario existe
        usuarioService.obtenerUsuarioEntity(request.getUsuario_id());

        // Validar que hay productos
        if (request.getProductos() == null || request.getProductos().isEmpty()) {
            throw new IllegalArgumentException("La lista de productos no puede estar vacía");
        }

        BigDecimal capitalDisponible = request.getCapital_disponible();
        List<ProductoDinamicoDTO> productosCliente = request.getProductos();

        // Convertir a items para el algoritmo knapsack
        List<KnapsackItem> items = productosCliente.stream()
            .map(p -> new KnapsackItem(
                p.getNombre(),
                p.getPrecio(),
                p.getPorcentaje_ganancia()
            ))
            .collect(Collectors.toList());

        // Filtrar items viables (costo <= capital)
        List<KnapsackItem> itemsViables = items.stream()
            .filter(item -> item.costo.compareTo(capitalDisponible) <= 0)
            .collect(Collectors.toList());

        // Si no hay items viables, lanzar excepción
        if (itemsViables.isEmpty()) {
            BigDecimal productoMasBarato = items.stream()
                .map(item -> item.costo)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
            
            BigDecimal diferenciaNecesaria = productoMasBarato.subtract(capitalDisponible);
            
            log.warn("Fondos insuficientes. Capital: {}, Producto más barato: {}", 
                capitalDisponible, productoMasBarato);
            
            throw new FondosInsuficientesException(capitalDisponible, productoMasBarato, diferenciaNecesaria);
        }

        // Ejecutar algoritmo knapsack 0/1
        KnapsackResult resultado = resolverKnapsack(itemsViables, capitalDisponible);

        // Construir la simulación a partir del resultado
        Simulacion simulacion = construirSimulacion(request.getUsuario_id(), capitalDisponible, resultado);
        
        // Guardar en BD
        Simulacion simulacionGuardada = simulacionRepository.save(simulacion);
        log.info("Simulación guardada con id: {}", simulacionGuardada.getId());

        return convertToDTO(simulacionGuardada);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SimulacionResponseDTO> obtenerSimulacionesPorUsuario(UUID usuarioId) {
        log.debug("Obteniendo simulaciones para usuario: {}", usuarioId);
        
        // Validar que el usuario existe
        usuarioService.obtenerUsuarioEntity(usuarioId);
        
        return simulacionRepository.findByUsuarioId(usuarioId).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SimulacionResponseDTO obtenerSimulacion(UUID simulacionId) {
        log.debug("Obteniendo simulación con id: {}", simulacionId);
        Simulacion simulacion = simulacionRepository.findById(simulacionId)
            .orElseThrow(() -> new ResourceNotFoundException("Simulación", simulacionId.toString()));
        return convertToDTO(simulacion);
    }

    private KnapsackResult resolverKnapsack(List<KnapsackItem> items, BigDecimal capacidad) {
        log.debug("Resolviendo knapsack con {} items y capacidad {}", items.size(), capacidad);
        
        // Ordenar items por ROI (retorno porcentaje) en orden descendente
        List<KnapsackItem> itemsOrdenados = items.stream()
            .sorted((a, b) -> b.porcentaje.compareTo(a.porcentaje))
            .collect(Collectors.toList());

        // Greedy approach: seleccionar items en orden de ROI mientras quepan
        List<KnapsackItem> itemsSeleccionados = new ArrayList<>();
        BigDecimal costoAcumulado = BigDecimal.ZERO;

        for (KnapsackItem item : itemsOrdenados) {
            if (costoAcumulado.add(item.costo).compareTo(capacidad) <= 0) {
                itemsSeleccionados.add(item);
                costoAcumulado = costoAcumulado.add(item.costo);
            }
        }

        BigDecimal costoTotal = itemsSeleccionados.stream()
            .map(item -> item.costo)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal gananciaTotal = itemsSeleccionados.stream()
            .map(item -> item.costo.multiply(item.porcentaje)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal capitalRestante = capacidad.subtract(costoTotal);
        
        BigDecimal retornoTotalPorcentaje = BigDecimal.ZERO;
        if (costoTotal.compareTo(BigDecimal.ZERO) > 0) {
            retornoTotalPorcentaje = gananciaTotal
                .multiply(BigDecimal.valueOf(100))
                .divide(costoTotal, 2, RoundingMode.HALF_UP);
        }

        BigDecimal eficienciaCapital = costoTotal
            .multiply(BigDecimal.valueOf(100))
            .divide(capacidad, 2, RoundingMode.HALF_UP);

        return KnapsackResult.builder()
            .itemsSeleccionados(itemsSeleccionados)
            .costoTotal(costoTotal)
            .gananciaTotal(gananciaTotal)
            .capitalRestante(capitalRestante)
            .retornoTotalPorcentaje(retornoTotalPorcentaje)
            .eficienciaCapital(eficienciaCapital)
            .build();
    }

    private Simulacion construirSimulacion(UUID usuarioId, BigDecimal capitalDisponible, 
                                          KnapsackResult resultado) {
        Set<SimulacionProducto> productosSet = new HashSet<>();
        
        int orden = 1;
        for (KnapsackItem item : resultado.getItemsSeleccionados()) {
            BigDecimal ganancia = item.costo.multiply(item.porcentaje)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            
            SimulacionProducto sp = SimulacionProducto.builder()
                .nombre(item.nombre)
                .precio(item.costo)
                .porcentajeGanancia(item.porcentaje)
                .gananciaEsperada(ganancia)
                .ordenSeleccion(orden++)
                .build();
            
            productosSet.add(sp);
        }

        String mensaje = "Simulación exitosa con ganancias óptimas";
        if (resultado.getGananciaTotal().compareTo(BigDecimal.ZERO) == 0) {
            mensaje = "Simulación con ganancias mínimas. Considere aumentar capital para mejores opciones.";
        }

        Simulacion simulacion = Simulacion.builder()
            .usuarioId(usuarioId)
            .capitalDisponible(capitalDisponible)
            .gananciaTotal(resultado.getGananciaTotal())
            .costoTotal(resultado.getCostoTotal())
            .capitalRestante(resultado.getCapitalRestante())
            .retornoTotalPorcentaje(resultado.getRetornoTotalPorcentaje())
            .eficienciaCapital(resultado.getEficienciaCapital())
            .productosSeleccionados(productosSet)
            .mensaje(mensaje)
            .build();

        // Establecer referencia bidireccional
        productosSet.forEach(sp -> sp.setSimulacion(simulacion));

        return simulacion;
    }

    private SimulacionResponseDTO convertToDTO(Simulacion simulacion) {
        List<ProductoSeleccionadoDTO> productosDTO = simulacion.getProductosSeleccionados().stream()
            .sorted(Comparator.comparingInt(sp -> sp.getOrdenSeleccion() != null ? sp.getOrdenSeleccion() : 0))
            .map(sp -> ProductoSeleccionadoDTO.builder()
                .nombre(sp.getNombre())
                .precio(sp.getPrecio())
                .porcentaje_ganancia(sp.getPorcentajeGanancia())
                .ganancia_esperada(sp.getGananciaEsperada())
                .build())
            .collect(Collectors.toList());

        return SimulacionResponseDTO.builder()
            .id(simulacion.getId())
            .usuario_id(simulacion.getUsuarioId())
            .fecha_simulacion(simulacion.getFechaSimulacion())
            .capital_disponible(simulacion.getCapitalDisponible())
            .productos_seleccionados(productosDTO)
            .costo_total(simulacion.getCostoTotal())
            .capital_restante(simulacion.getCapitalRestante())
            .ganancia_total(simulacion.getGananciaTotal())
            .retorno_total_porcentaje(simulacion.getRetornoTotalPorcentaje())
            .eficiencia_capital(simulacion.getEficienciaCapital())
            .mensaje(simulacion.getMensaje())
            .build();
    }

    // Clase interna para representar un item en el knapsack
    private static class KnapsackItem {
        String nombre;
        BigDecimal costo;
        BigDecimal porcentaje;

        KnapsackItem(String nombre, BigDecimal costo, BigDecimal porcentaje) {
            this.nombre = nombre;
            this.costo = costo;
            this.porcentaje = porcentaje;
        }
    }

    // Clase interna para representar el resultado del knapsack
    @lombok.Builder
    private static class KnapsackResult {
        List<KnapsackItem> itemsSeleccionados;
        BigDecimal costoTotal;
        BigDecimal gananciaTotal;
        BigDecimal capitalRestante;
        BigDecimal retornoTotalPorcentaje;
        BigDecimal eficienciaCapital;

        public List<KnapsackItem> getItemsSeleccionados() {
            return itemsSeleccionados;
        }

        public BigDecimal getCostoTotal() {
            return costoTotal;
        }

        public BigDecimal getGananciaTotal() {
            return gananciaTotal;
        }

        public BigDecimal getCapitalRestante() {
            return capitalRestante;
        }

        public BigDecimal getRetornoTotalPorcentaje() {
            return retornoTotalPorcentaje;
        }

        public BigDecimal getEficienciaCapital() {
            return eficienciaCapital;
        }
    }
}
