package ar.unrn;

import java.time.LocalDate;

public class ExcesoVelocidad extends Infraccion {
    public ExcesoVelocidad(String patente, LocalDate fecha, int kmExcedidos) {
        super(patente, fecha);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public long calcularMultaCentavos() {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public int puntosDescontados() {
        throw new UnsupportedOperationException("Completar");
    }
}
