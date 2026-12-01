package ar.unrn;

public class ReglaMontoAlto implements ReglaFraude {
    public ReglaMontoAlto(double umbral, int puntaje) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public int puntajeRiesgo(Transaccion tx) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public String nombre() {
        throw new UnsupportedOperationException("Completar");
    }
}
