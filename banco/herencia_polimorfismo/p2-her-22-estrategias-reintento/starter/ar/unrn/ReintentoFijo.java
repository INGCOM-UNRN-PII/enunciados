package ar.unrn;

public class ReintentoFijo implements EstrategiaReintento {
    public ReintentoFijo(int maxReintentos, long esperaMs) {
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
