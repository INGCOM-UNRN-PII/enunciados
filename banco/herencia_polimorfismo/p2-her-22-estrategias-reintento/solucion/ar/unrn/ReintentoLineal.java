package ar.unrn;

public class ReintentoLineal implements EstrategiaReintento {
    private final int maxReintentos;
    private final long pasoMs;

    public ReintentoLineal(int maxReintentos, long pasoMs) {
        if (maxReintentos < 0 || pasoMs < 0) {
            throw new IllegalArgumentException("maxReintentos y pasoMs deben ser >= 0");
        }
        this.maxReintentos = maxReintentos;
        this.pasoMs = pasoMs;
    }

    @Override
    public boolean debeReintentar(int intentoFallido) {
        if (intentoFallido < 1) throw new IllegalArgumentException("Intento >= 1");
        return intentoFallido <= maxReintentos;
    }

    @Override
    public long esperaMilisegundos(int intentoFallido) {
        if (intentoFallido < 1) throw new IllegalArgumentException("Intento >= 1");
        return pasoMs * intentoFallido;
    }
}
