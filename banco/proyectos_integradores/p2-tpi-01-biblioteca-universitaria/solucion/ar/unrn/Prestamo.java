package ar.unrn;

import java.time.LocalDate;

public record Prestamo(String isbn, String legajoSocio, LocalDate fechaPrestamo, LocalDate fechaVencimiento) {
    public boolean estaVencido(LocalDate fechaActual) {
        if (fechaActual == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula");
        }
        return fechaActual.isAfter(fechaVencimiento);
    }
}
