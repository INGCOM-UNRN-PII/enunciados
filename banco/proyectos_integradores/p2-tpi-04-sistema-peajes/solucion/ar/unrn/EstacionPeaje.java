package ar.unrn;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class EstacionPeaje {
    private final Map<String, CuentaTelepeaje> cuentas = new HashMap<>();
    private double recaudado;

    public void registrarCuenta(CuentaTelepeaje cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("Cuenta nula");
        }
        cuentas.put(cuenta.patente(), cuenta);
    }

    public double cobrarPase(String patente, LocalTime hora) {
        if (hora == null || patente == null) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        CuentaTelepeaje cuenta = cuentas.get(patente);
        if (cuenta == null) {
            throw new NoSuchElementException("Patente no registrada");
        }
        double importe = cuenta.categoria().tarifaBase();
        if (esHoraPico(hora)) {
            importe *= 1.25;
        }
        cuenta.debitar(importe);
        recaudado += importe;
        return importe;
    }

    public double totalRecaudado() {
        return recaudado;
    }

    private boolean esHoraPico(LocalTime h) {
        boolean manana = !h.isBefore(LocalTime.of(7, 0)) && !h.isAfter(LocalTime.of(10, 0));
        boolean tarde = !h.isBefore(LocalTime.of(17, 0)) && !h.isAfter(LocalTime.of(20, 0));
        return manana || tarde;
    }
}
