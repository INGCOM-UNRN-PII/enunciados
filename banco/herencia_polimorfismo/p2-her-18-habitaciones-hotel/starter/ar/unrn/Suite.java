package ar.unrn;

public class Suite extends Habitacion {
    public Suite(int numero, long precioBaseNocheCentavos, long cargoServicioPorNocheCentavos) {
        super(numero, precioBaseNocheCentavos, 4);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    protected long tarifaNeta(int noches, int huespedes) {
        throw new UnsupportedOperationException("Completar");
    }
}
