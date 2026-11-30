package ar.unrn;

import java.time.LocalDate;
import java.util.Objects;

public class RelojFijo implements Reloj {
    private LocalDate actual;

    public RelojFijo(LocalDate fechaInicial) {
        this.actual = Objects.requireNonNull(fechaInicial);
    }

    public void avanzarDias(int dias) {
        if (dias < 0) throw new IllegalArgumentException("Días negativos");
        actual = actual.plusDays(dias);
    }

    @Override
    public LocalDate hoy() {
        return actual;
    }
}
