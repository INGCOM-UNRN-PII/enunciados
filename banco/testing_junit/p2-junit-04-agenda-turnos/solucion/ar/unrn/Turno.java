package ar.unrn;

import java.time.LocalDateTime;

public record Turno(String paciente, LocalDateTime inicio, int duracionMinutos) {
    public Turno {
        if (paciente == null || paciente.isBlank()) {
            throw new IllegalArgumentException("Paciente obligatorio");
        }
        if (inicio == null) {
            throw new IllegalArgumentException("Inicio obligatorio");
        }
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("Duración debe ser positiva");
        }
    }

    public LocalDateTime fin() {
        return inicio.plusMinutes(duracionMinutos);
    }

    public boolean seSolapaCon(Turno otro) {
        return this.inicio.isBefore(otro.fin()) && otro.inicio.isBefore(this.fin());
    }
}
