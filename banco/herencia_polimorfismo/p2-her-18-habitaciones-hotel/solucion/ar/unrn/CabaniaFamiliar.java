package ar.unrn;

public class CabaniaFamiliar extends Habitacion {
    public CabaniaFamiliar(int numero, long precioBaseNocheCentavos, int capacidadMaxima) {
        super(numero, precioBaseNocheCentavos, capacidadMaxima);
    }

    @Override
    protected long tarifaNeta(int noches, int huespedes) {
        long bruto = noches * precioBaseNocheCentavos();
        if (noches >= 5) {
            return bruto - (bruto * 15) / 100;
        }
        return bruto;
    }
}
