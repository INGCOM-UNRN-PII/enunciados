package ar.unrn;

public final class EventoJuego {
    private final int puntosBase;
    private final int rachaActual;
    private final boolean esJefe;

    public EventoJuego(int puntosBase, int rachaActual, boolean esJefe) {
        if (puntosBase < 0 || rachaActual < 0) {
            throw new IllegalArgumentException("Puntos base y racha deben ser >= 0");
        }
        this.puntosBase = puntosBase;
        this.rachaActual = rachaActual;
        this.esJefe = esJefe;
    }

    public int puntosBase() {
        return puntosBase;
    }

    public int rachaActual() {
        return rachaActual;
    }

    public boolean esJefe() {
        return esJefe;
    }
}
