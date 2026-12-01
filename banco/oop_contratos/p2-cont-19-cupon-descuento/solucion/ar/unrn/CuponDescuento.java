package ar.unrn;

import java.time.LocalDate;

public class CuponDescuento {
    private final String codigo;
    private final int porcentajeDescuento;
    private final int usosMaximos;
    private final LocalDate fechaVencimiento;
    private int usosActuales;

    public CuponDescuento(String codigo, int porcentajeDescuento, int usosMaximos, LocalDate fechaVencimiento) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }
        if (porcentajeDescuento < 1 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("Porcentaje fuera de rango [1..100]");
        }
        if (usosMaximos < 1) {
            throw new IllegalArgumentException("Los usos máximos deben ser >= 1");
        }
        if (fechaVencimiento == null) {
            throw new IllegalArgumentException("La fecha de vencimiento es obligatoria");
        }
        this.codigo = codigo.trim().toUpperCase();
        this.porcentajeDescuento = porcentajeDescuento;
        this.usosMaximos = usosMaximos;
        this.fechaVencimiento = fechaVencimiento;
        this.usosActuales = 0;
    }

    public boolean esValidoEn(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        return !fecha.isAfter(fechaVencimiento) && usosActuales < usosMaximos;
    }

    public long aplicar(long montoCentavos, LocalDate fecha) {
        if (montoCentavos < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        if (!esValidoEn(fecha)) {
            throw new IllegalStateException("El cupón está vencido o agotado");
        }
        usosActuales++;
        long descuento = (montoCentavos * porcentajeDescuento) / 100;
        return montoCentavos - descuento;
    }

    public String codigo() {
        return codigo;
    }

    public int porcentajeDescuento() {
        return porcentajeDescuento;
    }

    public int usosRestantes() {
        return usosMaximos - usosActuales;
    }

    public LocalDate fechaVencimiento() {
        return fechaVencimiento;
    }
}
