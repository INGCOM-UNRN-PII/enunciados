package ar.unrn;

import java.util.Objects;

public final class Duracion implements Comparable<Duracion> {
    private final long totalSegundos;

    private Duracion(long totalSegundos) {
        if (totalSegundos < 0) {
            throw new IllegalArgumentException("La duración no puede ser negativa");
        }
        this.totalSegundos = totalSegundos;
    }

    public static Duracion deSegundos(long segundos) {
        return new Duracion(segundos);
    }

    public static Duracion deMinutos(long minutos) {
        if (minutos < 0) {
            throw new IllegalArgumentException("Los minutos no pueden ser negativos");
        }
        return new Duracion(minutos * 60L);
    }

    public static Duracion deHMS(int horas, int minutos, int segundos) {
        if (horas < 0 || minutos < 0 || segundos < 0) {
            throw new IllegalArgumentException("Horas, minutos y segundos deben ser >= 0");
        }
        return new Duracion(horas * 3600L + minutos * 60L + segundos);
    }

    public long totalSegundos() {
        return totalSegundos;
    }

    public Duracion sumar(Duracion otra) {
        if (otra == null) {
            throw new IllegalArgumentException("La otra duración no puede ser nula");
        }
        return new Duracion(this.totalSegundos + otra.totalSegundos);
    }

    public Duracion restar(Duracion otra) {
        if (otra == null) {
            throw new IllegalArgumentException("La otra duración no puede ser nula");
        }
        if (otra.totalSegundos > this.totalSegundos) {
            throw new IllegalArgumentException("La resta no puede producir duración negativa");
        }
        return new Duracion(this.totalSegundos - otra.totalSegundos);
    }

    public Duracion escalar(int factor) {
        if (factor < 0) {
            throw new IllegalArgumentException("El factor no puede ser negativo");
        }
        return new Duracion(this.totalSegundos * factor);
    }

    public String formatear() {
        long h = totalSegundos / 3600;
        long m = (totalSegundos % 3600) / 60;
        long s = totalSegundos % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }

    @Override
    public int compareTo(Duracion otra) {
        return Long.compare(this.totalSegundos, otra.totalSegundos);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Duracion duracion)) return false;
        return totalSegundos == duracion.totalSegundos;
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalSegundos);
    }
}
