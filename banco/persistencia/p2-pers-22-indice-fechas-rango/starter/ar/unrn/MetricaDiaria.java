package ar.unrn;

import java.time.LocalDate;

public record MetricaDiaria(LocalDate fecha, String nombre, double valor) {
}
