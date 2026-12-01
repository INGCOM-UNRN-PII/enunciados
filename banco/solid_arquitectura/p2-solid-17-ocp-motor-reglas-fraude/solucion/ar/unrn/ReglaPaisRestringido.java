package ar.unrn;

import java.util.Set;

public class ReglaPaisRestringido implements ReglaFraude {
    private final Set<String> paises;
    private final int puntaje;

    public ReglaPaisRestringido(Set<String> paises, int puntaje) {
        this.paises = Set.copyOf(paises);
        this.puntaje = puntaje;
    }

    @Override
    public int puntajeRiesgo(Transaccion tx) {
        return paises.contains(tx.paisOrigen()) ? puntaje : 0;
    }

    @Override
    public String nombre() {
        return "PAIS_RESTRINGIDO";
    }
}
