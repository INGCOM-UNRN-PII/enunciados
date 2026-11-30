package ar.unrn;

import java.util.Objects;

public class CalculadoraEnvio {
    private EstrategiaEnvio estrategia;

    public CalculadoraEnvio(EstrategiaEnvio estrategiaInicial) {
        this.estrategia = Objects.requireNonNull(estrategiaInicial);
    }

    public void cambiarEstrategia(EstrategiaEnvio nueva) {
        this.estrategia = Objects.requireNonNull(nueva);
    }

    public double calcular(Paquete paquete) {
        return estrategia.calcularCosto(Objects.requireNonNull(paquete));
    }
}
