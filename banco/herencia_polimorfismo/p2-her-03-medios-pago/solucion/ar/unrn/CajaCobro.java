package ar.unrn;

import java.util.Objects;

public class CajaCobro {
    public double cobrar(double montoBase, MedioPago medio) {
        if (montoBase <= 0) throw new IllegalArgumentException("Monto base debe ser positivo");
        Objects.requireNonNull(medio, "Medio de pago obligatorio");
        return medio.calcularMontoFinal(montoBase);
    }
}
