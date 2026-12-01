package ar.unrn;

public class HabitacionEstandar extends Habitacion {
    public HabitacionEstandar(int numero, long precioBaseNocheCentavos) {
        super(numero, precioBaseNocheCentavos, 2);
    }

    @Override
    protected long tarifaNeta(int noches, int huespedes) {
        return noches * precioBaseNocheCentavos();
    }
}
