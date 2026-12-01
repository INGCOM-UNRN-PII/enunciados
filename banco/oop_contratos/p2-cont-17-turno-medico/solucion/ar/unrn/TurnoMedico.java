package ar.unrn;

import java.time.LocalDateTime;

public class TurnoMedico {
    private final String paciente;
    private final String especialidad;
    private LocalDateTime inicio;
    private final int duracionMinutos;
    private EstadoTurno estado;

    public TurnoMedico(String paciente, String especialidad, LocalDateTime inicio, int duracionMinutos) {
        if (paciente == null || paciente.isBlank()) {
            throw new IllegalArgumentException("El paciente es obligatorio");
        }
        if (especialidad == null || especialidad.isBlank()) {
            throw new IllegalArgumentException("La especialidad es obligatoria");
        }
        if (inicio == null) {
            throw new IllegalArgumentException("La fecha de inicio es obligatoria");
        }
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser positiva");
        }
        this.paciente = paciente.trim();
        this.especialidad = especialidad.trim();
        this.inicio = inicio;
        this.duracionMinutos = duracionMinutos;
        this.estado = EstadoTurno.RESERVADO;
    }

    public void reprogramar(LocalDateTime nuevoInicio) {
        if (nuevoInicio == null) {
            throw new IllegalArgumentException("La nueva fecha es obligatoria");
        }
        exigirReservado();
        this.inicio = nuevoInicio;
    }

    public void marcarAtendido() {
        exigirReservado();
        this.estado = EstadoTurno.ATENDIDO;
    }

    public void cancelar() {
        exigirReservado();
        this.estado = EstadoTurno.CANCELADO;
    }

    public boolean estaActivo() {
        return estado == EstadoTurno.RESERVADO;
    }

    public boolean seSuperponeCon(TurnoMedico otro) {
        if (otro == null) {
            throw new IllegalArgumentException("El otro turno no puede ser nulo");
        }
        if (this.estado == EstadoTurno.CANCELADO || otro.estado == EstadoTurno.CANCELADO) {
            return false;
        }
        LocalDateTime finThis = this.inicio.plusMinutes(this.duracionMinutos);
        LocalDateTime finOtro = otro.inicio.plusMinutes(otro.duracionMinutos);
        return this.inicio.isBefore(finOtro) && otro.inicio.isBefore(finThis);
    }

    public String paciente() {
        return paciente;
    }

    public String especialidad() {
        return especialidad;
    }

    public LocalDateTime inicio() {
        return inicio;
    }

    public int duracionMinutos() {
        return duracionMinutos;
    }

    public EstadoTurno estado() {
        return estado;
    }

    private void exigirReservado() {
        if (estado != EstadoTurno.RESERVADO) {
            throw new IllegalStateException("El turno no está reservado");
        }
    }
}
