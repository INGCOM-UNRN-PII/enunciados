package ar.unrn;

import java.util.HashMap;
import java.util.Map;

public class ControlStock {
    private final Map<String, Integer> disponibles = new HashMap<>();
    private final Map<String, Integer> reservados = new HashMap<>();

    private void validar(String sku, int cantidad) {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("SKU obligatorio");
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad positiva");
    }

    public void ingresar(String sku, int cantidad) {
        validar(sku, cantidad);
        disponibles.merge(sku, cantidad, Integer::sum);
    }

    public void reservar(String sku, int cantidad) {
        validar(sku, cantidad);
        int disp = disponible(sku);
        if (disp < cantidad) {
            throw new IllegalStateException("Stock disponible insuficiente");
        }
        disponibles.put(sku, disp - cantidad);
        reservados.merge(sku, cantidad, Integer::sum);
    }

    public void confirmarReserva(String sku, int cantidad) {
        validar(sku, cantidad);
        int res = reservado(sku);
        if (res < cantidad) {
            throw new IllegalStateException("Stock reservado insuficiente");
        }
        reservados.put(sku, res - cantidad);
    }

    public void liberarReserva(String sku, int cantidad) {
        validar(sku, cantidad);
        int res = reservado(sku);
        if (res < cantidad) {
            throw new IllegalStateException("Stock reservado insuficiente para liberar");
        }
        reservados.put(sku, res - cantidad);
        disponibles.merge(sku, cantidad, Integer::sum);
    }

    public int disponible(String sku) {
        return disponibles.getOrDefault(sku, 0);
    }

    public int reservado(String sku) {
        return reservados.getOrDefault(sku, 0);
    }
}
