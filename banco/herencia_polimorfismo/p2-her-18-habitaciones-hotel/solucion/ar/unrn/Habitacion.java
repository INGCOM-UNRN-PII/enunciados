package ar.unrn;

public abstract class Habitacion {
    private final int numero;
    private final long precioBaseNocheCentavos;
    private final int capacidadMaxima;

    protected Habitacion(int numero, long precioBaseNocheCentavos, int capacidadMaxima) {
        if (numero <= 0 || precioBaseNocheCentavos <= 0 || capacidadMaxima <= 0) {
            throw new IllegalArgumentException("Número, precio y capacidad deben ser positivos");
        }
        this.numero = numero;
        this.precioBaseNocheCentavos = precioBaseNocheCentavos;
        this.capacidadMaxima = capacidadMaxima;
    }

    public final long calcularTarifaCentavos(int noches, int huespedes) {
        if (noches < 1 || huespedes < 1) {
            throw new IllegalArgumentException("Noches y huéspedes deben ser >= 1");
        }
        if (huespedes > capacidadMaxima) {
            throw new IllegalStateException("Excede la capacidad máxima de la habitación");
        }
        return tarifaNeta(noches, huespedes);
    }

    protected abstract long tarifaNeta(int noches, int huespedes);

    public int numero() {
        return numero;
    }

    public long precioBaseNocheCentavos() {
        return precioBaseNocheCentavos;
    }

    public int capacidadMaxima() {
        return capacidadMaxima;
    }
}
