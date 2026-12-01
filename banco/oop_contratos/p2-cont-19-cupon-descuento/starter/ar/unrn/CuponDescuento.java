package ar.unrn;

import java.time.LocalDate;

public class CuponDescuento {
    public CuponDescuento(String codigo, int porcentajeDescuento, int usosMaximos, LocalDate fechaVencimiento) {
        throw new UnsupportedOperationException("Completar");
    }

    public boolean esValidoEn(LocalDate fecha) {
        throw new UnsupportedOperationException("Completar");
    }

    public long aplicar(long montoCentavos, LocalDate fecha) {
        throw new UnsupportedOperationException("Completar");
    }

    public String codigo() {
        throw new UnsupportedOperationException("Completar");
    }

    public int porcentajeDescuento() {
        throw new UnsupportedOperationException("Completar");
    }

    public int usosRestantes() {
        throw new UnsupportedOperationException("Completar");
    }

    public LocalDate fechaVencimiento() {
        throw new UnsupportedOperationException("Completar");
    }
}
