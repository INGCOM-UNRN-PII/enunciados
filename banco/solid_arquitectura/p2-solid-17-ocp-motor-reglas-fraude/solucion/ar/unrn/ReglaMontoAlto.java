package ar.unrn;

public class ReglaMontoAlto implements ReglaFraude {
    private final double umbral;
    private final int puntaje;

    public ReglaMontoAlto(double umbral, int puntaje) {
        this.umbral = umbral;
        this.puntaje = puntaje;
    }

    @Override
    public int puntajeRiesgo(Transaccion tx) {
        return tx.monto() > umbral ? puntaje : 0;
    }

    @Override
    public String nombre() {
        return "MONTO_ALTO";
    }
}
