package ec.edu.espe.usuarios.exception;

import java.math.BigDecimal;
import lombok.Getter;

@Getter
public class CapitalExcedeLimiteException extends RuntimeException {
    private final BigDecimal capitalSolicitado;
    private final BigDecimal capitalDisponible;

    public CapitalExcedeLimiteException(BigDecimal capitalSolicitado, BigDecimal capitalDisponible) {
        super(String.format("El capital solicitado para la simulación ($%.2f) excede su capital disponible ($%.2f).", capitalSolicitado, capitalDisponible));
        this.capitalSolicitado = capitalSolicitado;
        this.capitalDisponible = capitalDisponible;
    }
}
