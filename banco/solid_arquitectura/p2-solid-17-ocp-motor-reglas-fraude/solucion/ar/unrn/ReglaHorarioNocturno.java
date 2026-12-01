package ar.unrn;

public class ReglaHorarioNocturno implements ReglaFraude {
    private final int horaInicio;
    private final int horaFin;
    private final int puntaje;

    public ReglaHorarioNocturno(int horaInicio, int horaFin, int puntaje) {
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.puntaje = puntaje;
    }

    @Override
    public int puntajeRiesgo(Transaccion tx) {
        return (tx.horaDelDia() >= horaInicio && tx.horaDelDia() <= horaFin) ? puntaje : 0;
    }

    @Override
    public String nombre() {
        return "HORARIO_NOCTURNO";
    }
}
