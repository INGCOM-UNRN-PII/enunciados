package ar.unrn;

public class Suite extends Habitacion {
    private final long cargoServicioPorNocheCentavos;

    public Suite(int numero, long precioBaseNocheCentavos, long cargoServicioPorNocheCentavos) {
        super(numero, precioBaseNocheCentavos, 4);
        if (cargoServicioPorNocheCentavos < 0) {
            throw new IllegalArgumentException("El cargo de servicio no puede ser negativo");
        }
        this.cargoServicioPorNocheCentavos = cargoServicioPorNocheCentavos;
    }

    @Override
    protected long tarifaNeta(int noches, int huespedes) {
        return noches * (precioBaseNocheCentavos() + cargoServicioPorNocheCentavos);
    }
}
