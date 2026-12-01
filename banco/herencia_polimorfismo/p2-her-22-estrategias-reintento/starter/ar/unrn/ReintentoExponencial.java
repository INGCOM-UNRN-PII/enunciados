package ar.unrn;

public class ReintentoExponencial implements EstrategiaReintento {
    public ReintentoExponencial(int maxReintentos, long baseMs, long topeMs) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public boolean debeReintentar(int intentoFallido) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public long esperaMilisegundos(int intentoFallido) {
        throw new UnsupportedOperationException("Completar");
    }
}
