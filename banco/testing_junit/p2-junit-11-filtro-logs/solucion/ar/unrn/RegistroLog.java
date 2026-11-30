package ar.unrn;

import java.time.LocalDateTime;

public record RegistroLog(LocalDateTime fechaHora, NivelLog nivel, String mensaje) {}
