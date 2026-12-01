package ar.unrn;

import java.time.LocalDate;

public class EstacionamientoProhibido extends Infraccion {
    public EstacionamientoProhibido(String patente, LocalDate fecha) {
        super(patente, fecha);
    }

    @Override
    public long calcularMultaCentavos() {
        return 12000L;
    }

    @Override
    public int puntosDescontados() {
        return 2;
    }
}
