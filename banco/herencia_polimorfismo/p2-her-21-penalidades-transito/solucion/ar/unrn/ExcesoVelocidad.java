package ar.unrn;

import java.time.LocalDate;

public class ExcesoVelocidad extends Infraccion {
    private final int kmExcedidos;

    public ExcesoVelocidad(String patente, LocalDate fecha, int kmExcedidos) {
        super(patente, fecha);
        if (kmExcedidos <= 0) {
            throw new IllegalArgumentException("Los km excedidos deben ser positivos");
        }
        this.kmExcedidos = kmExcedidos;
    }

    @Override
    public long calcularMultaCentavos() {
        return kmExcedidos * 1500L;
    }

    @Override
    public int puntosDescontados() {
        return kmExcedidos > 30 ? 8 : 4;
    }
}
