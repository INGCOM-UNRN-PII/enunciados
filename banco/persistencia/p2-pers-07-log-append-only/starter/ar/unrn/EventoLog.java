package ar.unrn;

import java.time.Instant;

public record EventoLog(Instant fecha, String tipo, String mensaje) {
}
