package ar.unrn;

import java.time.LocalDate;

public record ConsultaMedica(LocalDate fecha, String profesional, String diagnostico) {
    public ConsultaMedica {
        if (fecha == null || profesional == null || profesional.isBlank()
                || diagnostico == null || diagnostico.isBlank()
                || profesional.contains(";") || diagnostico.contains(";")) {
            throw new IllegalArgumentException("Datos de consulta inválidos");
        }
    }
}
