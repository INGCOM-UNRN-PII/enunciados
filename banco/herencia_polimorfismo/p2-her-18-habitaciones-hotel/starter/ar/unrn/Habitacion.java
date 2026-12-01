package ar.unrn;

public abstract class Habitacion {
    protected Habitacion(int numero, long precioBaseNocheCentavos, int capacidadMaxima) {
        throw new UnsupportedOperationException("Completar");
    }

    public final long calcularTarifaCentavos(int noches, int huespedes) {
        throw new UnsupportedOperationException("Completar");
    }

    protected abstract long tarifaNeta(int noches, int huespedes);

    public int numero() {
        throw new UnsupportedOperationException("Completar");
    }

    public long precioBaseNocheCentavos() {
        throw new UnsupportedOperationException("Completar");
    }

    public int capacidadMaxima() {
        throw new UnsupportedOperationException("Completar");
    }
}
