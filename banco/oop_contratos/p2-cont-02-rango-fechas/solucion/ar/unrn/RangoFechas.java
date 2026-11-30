package ar.unrn;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public final class RangoFechas {
    private final LocalDate desde;
    private final LocalDate hasta;

    public RangoFechas(LocalDate desde, LocalDate hasta) {
        if (desde == null || hasta == null) {
            throw new IllegalArgumentException("Las fechas son obligatorias");
        }
        if (desde.isAfter(hasta)) {
            throw new IllegalArgumentException("La fecha desde no puede ser posterior a hasta");
        }
        this.desde = desde;
        this.hasta = hasta;
    }

    public LocalDate desde() { return desde; }
    public LocalDate hasta() { return hasta; }

    public boolean contiene(LocalDate fecha) {
        if (fecha == null) return false;
        return !fecha.isBefore(desde) && !fecha.isAfter(hasta);
    }

    public boolean seSolapaCon(RangoFechas otro) {
        if (otro == null) throw new IllegalArgumentException("El otro rango es obligatorio");
        return !this.desde.isAfter(otro.hasta) && !otro.desde.isAfter(this.hasta);
    }

    public long diasTotales() {
        return ChronoUnit.DAYS.between(desde, hasta) + 1;
    }

    public RangoFechas extenderHasta(LocalDate nuevaHasta) {
        if (nuevaHasta == null || nuevaHasta.isBefore(hasta)) {
            throw new IllegalArgumentException("La nueva fecha debe ser >= hasta actual");
        }
        return new RangoFechas(desde, nuevaHasta);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RangoFechas that)) return false;
        return desde.equals(that.desde) && hasta.equals(that.hasta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(desde, hasta);
    }
}
