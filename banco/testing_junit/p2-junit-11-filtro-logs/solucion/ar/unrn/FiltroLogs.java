package ar.unrn;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class FiltroLogs {
    public List<RegistroLog> filtrar(List<RegistroLog> logs, NivelLog nivelMinimo, LocalDateTime desde, LocalDateTime hasta) {
        Objects.requireNonNull(logs);
        Objects.requireNonNull(nivelMinimo);
        Objects.requireNonNull(desde);
        Objects.requireNonNull(hasta);
        if (desde.isAfter(hasta)) {
            throw new IllegalArgumentException("Rango temporal invertido");
        }
        return logs.stream()
                .filter(l -> l.nivel().ordinal() >= nivelMinimo.ordinal())
                .filter(l -> !l.fechaHora().isBefore(desde) && !l.fechaHora().isAfter(hasta))
                .toList();
    }
}
