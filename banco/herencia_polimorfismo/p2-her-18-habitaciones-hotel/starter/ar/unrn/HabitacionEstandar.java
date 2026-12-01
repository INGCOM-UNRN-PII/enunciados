package ar.unrn;

public class HabitacionEstandar extends Habitacion {
    public HabitacionEstandar(int numero, long precioBaseNocheCentavos) {
        super(numero, precioBaseNocheCentavos, 2);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    protected long tarifaNeta(int noches, int huespedes) {
        throw new UnsupportedOperationException("Completar");
    }
}
