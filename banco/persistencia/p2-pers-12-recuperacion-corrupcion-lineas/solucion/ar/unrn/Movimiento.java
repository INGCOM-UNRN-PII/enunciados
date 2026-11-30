package ar.unrn;

import java.time.LocalDate;

public record Movimiento(LocalDate fecha, String concepto, double monto) {
}
