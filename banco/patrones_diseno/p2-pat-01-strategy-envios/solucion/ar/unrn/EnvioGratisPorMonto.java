package ar.unrn;

import java.util.Objects;

public class EnvioGratisPorMonto implements EstrategiaEnvio {
    private final double montoMinimo;
    private final EstrategiaEnvio respaldo;

    public EnvioGratisPorMonto(double montoMinimo, EstrategiaEnvio respaldo) {
        if (montoMinimo < 0) throw new IllegalArgumentException("Monto mínimo negativo");
        this.montoMinimo = montoMinimo;
        this.respaldo = Objects.requireNonNull(respaldo);
    }

    @Override
    public double calcularCosto(Paquete p) {
        return p.valorDeclarado() >= montoMinimo ? 0.0 : respaldo.calcularCosto(p);
    }
}
