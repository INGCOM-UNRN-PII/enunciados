package ar.unrn;

import java.time.LocalDate;

public final class RangoFechas {
    public RangoFechas(LocalDate desde, LocalDate hasta) {
        throw new UnsupportedOperationException("Completar");
    }

    public LocalDate desde() { throw new UnsupportedOperationException("Completar"); }
    public LocalDate hasta() { throw new UnsupportedOperationException("Completar"); }
    public boolean contiene(LocalDate fecha) { throw new UnsupportedOperationException("Completar"); }
    public boolean seSolapaCon(RangoFechas otro) { throw new UnsupportedOperationException("Completar"); }
    public long diasTotales() { throw new UnsupportedOperationException("Completar"); }
    public RangoFechas extenderHasta(LocalDate nuevaHasta) { throw new UnsupportedOperationException("Completar"); }
}
