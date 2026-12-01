package ar.unrn;

public class RelojDigital {
    private int horas;
    private int minutos;
    private int segundos;

    public RelojDigital() {
        this(0, 0, 0);
    }

    public RelojDigital(int horas, int minutos, int segundos) {
        if (horas < 0 || horas > 23) {
            throw new IllegalArgumentException("Horas fuera de rango: " + horas);
        }
        if (minutos < 0 || minutos > 59) {
            throw new IllegalArgumentException("Minutos fuera de rango: " + minutos);
        }
        if (segundos < 0 || segundos > 59) {
            throw new IllegalArgumentException("Segundos fuera de rango: " + segundos);
        }
        this.horas = horas;
        this.minutos = minutos;
        this.segundos = segundos;
    }

    public void tick() {
        segundos++;
        if (segundos == 60) {
            segundos = 0;
            minutos++;
            if (minutos == 60) {
                minutos = 0;
                horas = (horas + 1) % 24;
            }
        }
    }

    public void adelantarMinutos(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad de minutos no puede ser negativa");
        }
        int totalMinutos = horas * 60 + minutos + cantidad;
        horas = (totalMinutos / 60) % 24;
        minutos = totalMinutos % 60;
    }

    public void reiniciar() {
        horas = 0;
        minutos = 0;
        segundos = 0;
    }

    public int horas() {
        return horas;
    }

    public int minutos() {
        return minutos;
    }

    public int segundos() {
        return segundos;
    }

    public String formatear() {
        return String.format("%02d:%02d:%02d", horas, minutos, segundos);
    }
}
