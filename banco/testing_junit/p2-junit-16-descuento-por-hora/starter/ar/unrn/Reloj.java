package ar.unrn;

import java.time.LocalTime;

@FunctionalInterface
public interface Reloj {
    LocalTime horaActual();
}
