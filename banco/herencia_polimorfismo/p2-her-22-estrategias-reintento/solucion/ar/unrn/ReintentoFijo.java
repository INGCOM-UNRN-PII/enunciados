package ar.unrn;

public class ReintentoFijo implements EstrategiaReintento {
    private final int maxReintentos;
    private final long esperaMs;

    public ReintentoFijo(int maxReintentos, long esperaMs) {
        if (maxReintentos < 0 || esperaMs < 0) {
            throw new IllegalArgumentException("maxReintentos y esperaMs deben ser >= 0");
        }
        this.maxReintentos = maxReintentos;
        this.esperaMs = esperaMs;
    }

    @Override
    public boolean debeReintentar(int intentoFallido) {
        if (intentoFallido < 1) throw new IllegalArgumentException("Intento >= 1");
        return intentoFallido <= maxReintentos;
    }

    @Override
    public long esperaMilisegundos(int intentoFallido) {
        if (intentoFallido < 1) throw new IllegalArgumentException("Intento >= 1");
        return esperaMs;
    }
}
