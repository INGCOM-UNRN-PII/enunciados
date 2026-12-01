package ar.unrn;

import java.time.LocalDate;

public class Cupon {
    private final String codigo;
    private final int porcentaje;
    private final double montoMinimo;
    private final LocalDate vencimiento;

    public Cupon(String codigo, int porcentaje, double montoMinimo, LocalDate vencimiento) {
        if (codigo == null || codigo.isBlank() || porcentaje < 1 || porcentaje > 100
                || montoMinimo < 0 || vencimiento == null) {
            throw new IllegalArgumentException("Datos de cupón inválidos");
        }
        this.codigo = codigo;
        this.porcentaje = porcentaje;
        this.montoMinimo = montoMinimo;
        this.vencimiento = vencimiento;
    }

    public String codigo() {
        return codigo;
    }

    public int porcentaje() {
        return porcentaje;
    }

    public double montoMinimo() {
        return montoMinimo;
    }

    public LocalDate vencimiento() {
        return vencimiento;
    }
}
