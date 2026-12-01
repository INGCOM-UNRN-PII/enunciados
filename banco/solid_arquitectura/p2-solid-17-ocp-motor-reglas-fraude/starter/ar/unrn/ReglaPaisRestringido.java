package ar.unrn;

import java.util.Set;

public class ReglaPaisRestringido implements ReglaFraude {
    public ReglaPaisRestringido(Set<String> paises, int puntaje) {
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
