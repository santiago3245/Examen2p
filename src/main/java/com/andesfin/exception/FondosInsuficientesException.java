package com.andesfin.exception;

import java.math.BigDecimal;

public class FondosInsuficientesException extends RuntimeException {
    private final BigDecimal capitalDisponible;
    private final BigDecimal productoMasBarato;
    private final BigDecimal diferenciaNecesaria;

    public FondosInsuficientesException(BigDecimal capitalDisponible, BigDecimal productoMasBarato, BigDecimal diferenciaNecesaria) {
        super("Fondos insuficientes para adquirir cualquier producto de la lista.");
        this.capitalDisponible = capitalDisponible;
        this.productoMasBarato = productoMasBarato;
        this.diferenciaNecesaria = diferenciaNecesaria;
    }

    public BigDecimal getCapitalDisponible() {
        return capitalDisponible;
    }

    public BigDecimal getProductoMasBarato() {
        return productoMasBarato;
    }

    public BigDecimal getDiferenciaNecesaria() {
        return diferenciaNecesaria;
    }
}
