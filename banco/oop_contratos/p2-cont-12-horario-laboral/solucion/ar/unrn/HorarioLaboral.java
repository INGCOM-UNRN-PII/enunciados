package ar.unrn;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Objects;

public final class HorarioLaboral {
    private final LocalTime inicio;
    private final LocalTime fin;

    public HorarioLaboral(LocalTime inicio, LocalTime fin) {
        if (inicio == null || fin == null) {
            throw new IllegalArgumentException("Inicio y fin son obligatorios");
        }
        if (!inicio.isBefore(fin)) {
            throw new IllegalArgumentException("La hora de inicio debe ser estrictamente anterior al fin");
        }
        this.inicio = inicio;
        this.fin = fin;
    }

    public LocalTime inicio() {
        return inicio;
    }

    public LocalTime fin() {
        return fin;
    }

    public long duracionMinutos() {
        return Duration.between(inicio, fin).toMinutes();
    }

    public boolean incluye(LocalTime hora) {
        if (hora == null) {
            throw new IllegalArgumentException("La hora no puede ser nula");
        }
        return !hora.isBefore(inicio) && hora.isBefore(fin);
    }

    public boolean seSuperpone(HorarioLaboral otro) {
        if (otro == null) {
            throw new IllegalArgumentException("El otro horario no puede ser nulo");
        }
        return this.inicio.isBefore(otro.fin) && otro.inicio.isBefore(this.fin);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HorarioLaboral that)) return false;
        return inicio.equals(that.inicio) && fin.equals(that.fin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inicio, fin);
    }
}
