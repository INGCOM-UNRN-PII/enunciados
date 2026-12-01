package ar.unrn;

public class ReglaHorarioNocturno implements ReglaFraude {
    public ReglaHorarioNocturno(int horaInicio, int horaFin, int puntaje) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public int puntajeRiesgo(Transaccion tx) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public String nombre() {
        throw new UnsupportedOperationException("Completar");
    }
}
