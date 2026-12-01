package ar.unrn;

import java.util.HashMap;
import java.util.Map;

public class Estacionamiento {
    private final int capacidadTotal;
    private final double tarifaPorHora;
    private final Map<String, Integer> vehiculos = new HashMap<>();

    public Estacionamiento(int capacidadTotal, double tarifaPorHora) {
        if (capacidadTotal <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        if (tarifaPorHora <= 0) {
            throw new IllegalArgumentException("La tarifa por hora debe ser positiva");
        }
        this.capacidadTotal = capacidadTotal;
        this.tarifaPorHora = tarifaPorHora;
    }

    public void ingresar(String patente, int horaIngreso) {
        String normalizada = validarPatente(patente);
        validarHora(horaIngreso);
        if (vehiculos.containsKey(normalizada)) {
            throw new IllegalStateException("El vehículo ya está estacionado");
        }
        if (vehiculos.size() >= capacidadTotal) {
            throw new IllegalStateException("Estacionamiento completo");
        }
        vehiculos.put(normalizada, horaIngreso);
    }

    public double egresar(String patente, int horaSalida) {
        String normalizada = validarPatente(patente);
        validarHora(horaSalida);
        Integer horaIngreso = vehiculos.get(normalizada);
        if (horaIngreso == null) {
            throw new IllegalStateException("El vehículo no está estacionado");
        }
        if (horaSalida < horaIngreso) {
            throw new IllegalArgumentException("La hora de salida no puede ser anterior al ingreso");
        }
        vehiculos.remove(normalizada);
        int horas = Math.max(1, horaSalida - horaIngreso);
        return horas * tarifaPorHora;
    }

    public int lugaresDisponibles() {
        return capacidadTotal - vehiculos.size();
    }

    public int cantidadEstacionados() {
        return vehiculos.size();
    }

    public boolean estaEstacionado(String patente) {
        if (patente == null || patente.isBlank()) {
            return false;
        }
        return vehiculos.containsKey(patente.trim().toUpperCase());
    }

    private String validarPatente(String patente) {
        if (patente == null || patente.isBlank()) {
            throw new IllegalArgumentException("La patente es obligatoria");
        }
        return patente.trim().toUpperCase();
    }

    private void validarHora(int hora) {
        if (hora < 0 || hora > 23) {
            throw new IllegalArgumentException("Hora fuera de rango: " + hora);
        }
    }
}
