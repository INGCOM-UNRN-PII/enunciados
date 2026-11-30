package ar.unrn;

import java.time.LocalDate;
import java.util.Objects;

public class Cuota {
    private final String id;
    private final double monto;
    private final LocalDate fechaVencimiento;

    public Cuota(String id, double monto, LocalDate fechaVencimiento) {
        if (id == null || id.isBlank() || monto <= 0) {
            throw new IllegalArgumentException("Cuota inválida");
        }
        this.id = id;
        this.monto = monto;
        this.fechaVencimiento = Objects.requireNonNull(fechaVencimiento);
    }

    public String id() { return id; }
    public double monto() { return monto; }
    public LocalDate fechaVencimiento() { return fechaVencimiento; }
}
