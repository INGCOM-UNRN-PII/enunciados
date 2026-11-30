package ar.unrn;
import java.time.LocalDate;
public record Prestamo(String socio, String isbn, LocalDate fechaInicio, LocalDate fechaDevolucionEsperada) {}
