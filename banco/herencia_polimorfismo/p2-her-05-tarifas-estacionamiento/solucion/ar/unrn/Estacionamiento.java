package ar.unrn;

import java.util.Objects;

public class Estacionamiento {
    public double calcularEstadia(Vehiculo v, int horas) {
        Objects.requireNonNull(v);
        if (horas < 1) throw new IllegalArgumentException("Mínimo 1 hora");
        double total = v.tarifaPorHora() * horas;
        return horas >= 12 ? total * 0.80 : total;
    }
}
