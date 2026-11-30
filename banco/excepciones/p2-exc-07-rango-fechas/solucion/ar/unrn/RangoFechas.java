package ar.unrn;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RangoFechas {
    private final LocalDate inicio;
    private final LocalDate fin;

    public RangoFechas(LocalDate inicio, LocalDate fin) {
        if (inicio == null || fin == null) {
            throw new RangoInvalidoException("Las fechas no pueden ser nulas");
        }
        if (inicio.isAfter(fin)) {
            throw new RangoInvalidoException("La fecha de inicio es posterior a la de fin");
        }
        this.inicio = inicio;
        this.fin = fin;
    }

    public boolean contiene(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("Fecha nula");
        }
        return !fecha.isBefore(inicio) && !fecha.isAfter(fin);
    }

    public long diasInclusivos() {
        return ChronoUnit.DAYS.between(inicio, fin) + 1;
    }
}
