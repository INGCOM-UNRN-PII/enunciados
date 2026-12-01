package ar.unrn;

import java.util.List;

public class MotorPuntuacion {
    private final List<ReglaPuntuacion> reglas;

    public MotorPuntuacion(List<ReglaPuntuacion> reglas) {
        if (reglas == null) {
            throw new IllegalArgumentException("Las reglas no pueden ser nulas");
        }
        for (ReglaPuntuacion r : reglas) {
            if (r == null) {
                throw new IllegalArgumentException("Ninguna regla puede ser nula");
            }
        }
        this.reglas = List.copyOf(reglas);
    }

    public int evaluar(EventoJuego evento) {
        if (evento == null) {
            throw new IllegalArgumentException("El evento no puede ser nulo");
        }
        int total = 0;
        for (ReglaPuntuacion r : reglas) {
            total += r.calcularPuntos(evento);
        }
        return total;
    }
}
