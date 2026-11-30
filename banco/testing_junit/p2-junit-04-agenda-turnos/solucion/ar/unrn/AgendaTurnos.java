package ar.unrn;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class AgendaTurnos {
    private final Reloj reloj;
    private final List<Turno> turnos = new ArrayList<>();

    public AgendaTurnos(Reloj reloj) {
        this.reloj = Objects.requireNonNull(reloj, "El reloj es obligatorio");
    }

    public void agendar(Turno turno) {
        if (turno == null) {
            throw new IllegalArgumentException("El turno no puede ser nulo");
        }
        if (turno.inicio().isBefore(reloj.ahora())) {
            throw new IllegalStateException("No se puede agendar un turno en el pasado");
        }
        for (Turno existente : turnos) {
            if (existente.seSolapaCon(turno)) {
                throw new IllegalStateException("El turno se solapa con otro existente");
            }
        }
        turnos.add(turno);
    }

    public List<Turno> turnosDelDia(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula");
        }
        return turnos.stream()
                .filter(t -> t.inicio().toLocalDate().equals(fecha))
                .sorted(Comparator.comparing(Turno::inicio))
                .toList();
    }
}
