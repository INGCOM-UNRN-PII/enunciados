package ar.unrn;

public interface ReglaFraude {
    int puntajeRiesgo(Transaccion tx);
    String nombre();
}
