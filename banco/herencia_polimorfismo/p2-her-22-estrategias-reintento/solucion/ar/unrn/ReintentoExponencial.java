package ar.unrn;

public class ReintentoExponencial implements EstrategiaReintento {
    private final int maxReintentos;
    private final long baseMs;
    private final long topeMs;

    public ReintentoExponencial(int maxReintentos, long baseMs, long topeMs) {
        if (maxReintentos < 0 || baseMs <= 0 || topeMs < baseMs) {
            throw new IllegalArgumentException("Parámetros de backoff exponencial inválidos");
        }
        this.maxReintentos = maxReintentos;
        this.baseMs = baseMs;
        this.topeMs = topeMs;
    }

    @Override
    public boolean debeReintentar(int intentoFallido) {
        if (intentoFallido < 1) throw new IllegalArgumentException("Intento >= 1");
        return intentoFallido <= maxReintentos;
    }

    @Override
    public long esperaMilisegundos(int intentoFallido) {
        if (intentoFallido < 1) throw new IllegalArgumentException("Intento >= 1");
        int shift = Math.min(intentoFallido - 1, 30);
        long calc = baseMs * (1L << shift);
        return Math.min(topeMs, calc);
    }
}
