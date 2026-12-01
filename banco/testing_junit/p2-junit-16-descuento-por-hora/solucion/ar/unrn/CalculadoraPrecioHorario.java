package ar.unrn;

import java.time.LocalTime;

public class CalculadoraPrecioHorario {
    private final Reloj reloj;

    public CalculadoraPrecioHorario(Reloj reloj) {
        if (reloj == null) {
            throw new IllegalArgumentException("El reloj no puede ser nulo");
        }
        this.reloj = reloj;
    }

    public double calcular(double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser positivo");
        }
        LocalTime hora = reloj.horaActual();
        int h = hora.getHour();
        if (h >= 18 && h < 20) {
            return precioBase * 0.75;
        }
        if (h >= 22 || h < 6) {
            return precioBase * 1.10;
        }
        return precioBase;
    }
}
