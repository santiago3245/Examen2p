package ec.edu.espe.usuarios.exception;

import lombok.Getter;
import java.math.BigDecimal;

@Getter
public class FondosInsuficientesException extends RuntimeException {
    private final BigDecimal capitalDisponible;
    private final BigDecimal productoMasBarato;
    private final BigDecimal diferenciaNecesaria;

    public FondosInsuficientesException(BigDecimal capitalDisponible, BigDecimal productoMasBarato, BigDecimal diferenciaNecesaria) {
        super("Fondos insuficientes");
        this.capitalDisponible = capitalDisponible;
        this.productoMasBarato = productoMasBarato;
        this.diferenciaNecesaria = diferenciaNecesaria;
    }
}
