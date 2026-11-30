package ar.unrn;

public class PasarelaSimulada implements PasarelaPago {
    private final double limiteMaximo;
    private int secuencia = 1;

    public PasarelaSimulada(double limiteMaximo) {
        if (limiteMaximo < 0) throw new IllegalArgumentException("Límite negativo");
        this.limiteMaximo = limiteMaximo;
    }

    @Override
    public ResultadoCobro cobrar(String tarjeta, double monto) {
        if (monto <= limiteMaximo) {
            return new ResultadoCobro(true, "TX-" + (secuencia++), null);
        }
        return new ResultadoCobro(false, null, "Fondos insuficientes");
    }
}
