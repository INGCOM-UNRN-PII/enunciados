package ar.unrn.dominio;

import java.time.LocalDateTime;

public record Turno(String paciente, LocalDateTime fechaHora) {
    public Turno {
        if (paciente == null || paciente.isBlank() || fechaHora == null) {
            throw new IllegalArgumentException("Datos de turno inválidos");
        }
    }
}
