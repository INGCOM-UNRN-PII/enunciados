package ar.unrn;

public class Termostato {
    private static final double HISTERESIS = 0.5;
    private final double minObjetivo;
    private final double maxObjetivo;
    private double temperaturaActual;
    private double temperaturaObjetivo;
    private boolean encendido;

    public Termostato(double temperaturaInicial, double minObjetivo, double maxObjetivo) {
        if (minObjetivo >= maxObjetivo) {
            throw new IllegalArgumentException("El mínimo debe ser menor al máximo");
        }
        this.temperaturaActual = temperaturaInicial;
        this.minObjetivo = minObjetivo;
        this.maxObjetivo = maxObjetivo;
        this.temperaturaObjetivo = (minObjetivo + maxObjetivo) / 2.0;
        this.encendido = false;
    }

    public void encender() {
        this.encendido = true;
    }

    public void apagar() {
        this.encendido = false;
    }

    public boolean estaEncendido() {
        return encendido;
    }

    public void fijarObjetivo(double objetivo) {
        if (objetivo < minObjetivo || objetivo > maxObjetivo) {
            throw new IllegalArgumentException("Objetivo fuera de rango permitido");
        }
        this.temperaturaObjetivo = objetivo;
    }

    public void actualizarTemperaturaAmbiente(double nuevaTemp) {
        this.temperaturaActual = nuevaTemp;
    }

    public boolean necesitaCalefaccion() {
        return encendido && temperaturaActual < temperaturaObjetivo - HISTERESIS;
    }

    public boolean necesitaRefrigeracion() {
        return encendido && temperaturaActual > temperaturaObjetivo + HISTERESIS;
    }

    public double temperaturaActual() {
        return temperaturaActual;
    }

    public double temperaturaObjetivo() {
        return temperaturaObjetivo;
    }
}
