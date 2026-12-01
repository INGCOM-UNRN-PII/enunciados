package ar.unrn;

import java.time.LocalDate;

public record Prestamo(String isbn, String legajoSocio, LocalDate fechaPrestamo, LocalDate fechaVencimiento) {
    public boolean estaVencido(LocalDate fechaActual) {
        throw new UnsupportedOperationException("Completar");
    }
}
