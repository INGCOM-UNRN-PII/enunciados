package ar.unrn;

import java.time.LocalDate;

public class ReservaHotel {
    public ReservaHotel(String huesped, int capacidadMaxima, int cantidadHuespedes,
                        LocalDate ingreso, LocalDate egreso, long tarifaPorNocheCentavos) {
        throw new UnsupportedOperationException("Completar");
    }

    public void confirmar() { throw new UnsupportedOperationException("Completar"); }
    public void cancelar() { throw new UnsupportedOperationException("Completar"); }
    public void cambiarHuespedes(int nuevaCantidad) { throw new UnsupportedOperationException("Completar"); }
    public long costoTotalCentavos() { throw new UnsupportedOperationException("Completar"); }
    public EstadoReserva estado() { throw new UnsupportedOperationException("Completar"); }
}
