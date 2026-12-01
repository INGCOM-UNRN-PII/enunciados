package ar.unrn;

public enum PrioridadTurno {
    VIP(3),
    PRIORITARIO(2),
    GENERAL(1);

    private final int nivel;

    PrioridadTurno(int nivel) {
        this.nivel = nivel;
    }

    public int nivel() {
        return nivel;
    }
}
