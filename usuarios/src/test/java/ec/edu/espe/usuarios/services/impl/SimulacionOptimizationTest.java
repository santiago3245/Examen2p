package ec.edu.espe.usuarios.services.impl;

import ec.edu.espe.usuarios.entity.ProductoFinanciero;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimulacionOptimizationTest {

    @Test
    void testOptimalCombinationKnapsack() {
        // Instantiate service with null dependency mocks since findOptimalCombination doesn't use them
        SimulacionServiceImpl service = new SimulacionServiceImpl(null, null, null);

        ProductoFinanciero p1 = ProductoFinanciero.builder()
                .nombre("Fondo Acciones Tech")
                .costo(new BigDecimal("1000.00"))
                .porcentajeRetorno(new BigDecimal("8.50"))
                .build();
        ProductoFinanciero p2 = ProductoFinanciero.builder()
                .nombre("Bonos Corporativos AAA")
                .costo(new BigDecimal("500.00"))
                .porcentajeRetorno(new BigDecimal("5.25"))
                .build();
        ProductoFinanciero p3 = ProductoFinanciero.builder()
                .nombre("ETF Global")
                .costo(new BigDecimal("1500.00"))
                .porcentajeRetorno(new BigDecimal("12.00"))
                .build();
        ProductoFinanciero p4 = ProductoFinanciero.builder()
                .nombre("Fondo de Dividendos")
                .costo(new BigDecimal("800.00"))
                .porcentajeRetorno(new BigDecimal("6.75"))
                .build();

        List<ProductoFinanciero> products = Arrays.asList(p1, p2, p3, p4);

        // Budget of 3000.00
        List<ProductoFinanciero> result = service.findOptimalCombination(products, 3000.00);

        // Under 3000, the best choice is ETF Global (1500, 12% -> 180), Fondo Acciones Tech (1000, 8.5% -> 85), and Bonos Corporativos AAA (500, 5.25% -> 26.25)
        // Total cost: 3000. Total gain: 291.25.
        // Selecting Fondo de Dividendos (800) instead of Bonos AAA (500) makes total cost 1500+1000+800=3300 (over budget).
        // Selecting ETF + Fondo de Dividendos + Bonos AAA = 1500+800+500=2800 (gain: 180 + 54 + 26.25 = 260.25).
        
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(p -> p.getNombre().equals("Fondo Acciones Tech")));
        assertTrue(result.stream().anyMatch(p -> p.getNombre().equals("Bonos Corporativos AAA")));
        assertTrue(result.stream().anyMatch(p -> p.getNombre().equals("ETF Global")));
        assertFalse(result.stream().anyMatch(p -> p.getNombre().equals("Fondo de Dividendos")));
    }
}
