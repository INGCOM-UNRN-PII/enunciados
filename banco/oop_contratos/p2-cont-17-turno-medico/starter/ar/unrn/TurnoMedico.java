package ar.unrn;

import java.time.LocalDateTime;

public class TurnoMedico {
    public TurnoMedico(String paciente, String especialidad, LocalDateTime inicio, int duracionMinutos) {
        throw new UnsupportedOperationException("Completar");
    }

    public void reprogramar(LocalDateTime nuevoInicio) {
        throw new UnsupportedOperationException("Completar");
    }

    public void marcarAtendido() {
        throw new UnsupportedOperationException("Completar");
    }

    public void cancelar() {
        throw new UnsupportedOperationException("Completar");
    }

    public boolean estaActivo() {
        throw new UnsupportedOperationException("Completar");
    }

    public boolean seSuperponeCon(TurnoMedico otro) {
        throw new UnsupportedOperationException("Completar");
    }

    public String paciente() {
        throw new UnsupportedOperationException("Completar");
    }

    public String especialidad() {
        throw new UnsupportedOperationException("Completar");
    }

    public LocalDateTime inicio() {
        throw new UnsupportedOperationException("Completar");
    }

    public int duracionMinutos() {
        throw new UnsupportedOperationException("Completar");
    }

    public EstadoTurno estado() {
        throw new UnsupportedOperationException("Completar");
    }
}
