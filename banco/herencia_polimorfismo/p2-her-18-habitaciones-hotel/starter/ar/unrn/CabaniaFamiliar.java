package ar.unrn;

public class CabaniaFamiliar extends Habitacion {
    public CabaniaFamiliar(int numero, long precioBaseNocheCentavos, int capacidadMaxima) {
        super(numero, precioBaseNocheCentavos, capacidadMaxima);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    protected long tarifaNeta(int noches, int huespedes) {
        throw new UnsupportedOperationException("Completar");
    }
}
