package ar.unrn;

import java.time.LocalDateTime;

public record Reserva(String id, String codigoSala, String cliente, LocalDateTime inicio, LocalDateTime fin, double montoTotal) {
}
