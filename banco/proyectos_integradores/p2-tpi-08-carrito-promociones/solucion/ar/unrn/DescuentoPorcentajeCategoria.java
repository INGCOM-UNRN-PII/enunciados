package ar.unrn;

import java.util.List;

public class DescuentoPorcentajeCategoria implements Promocion {
    private final String categoria;
    private final double porcentaje;

    public DescuentoPorcentajeCategoria(String categoria, double porcentaje) {
        if (categoria == null || categoria.isBlank() || porcentaje <= 0 || porcentaje > 100) {
            throw new IllegalArgumentException("Parámetros de promoción inválidos");
        }
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularDescuento(List<ItemCarrito> items) {
        double suma = 0;
        for (ItemCarrito item : items) {
            if (item.categoria().equals(categoria)) {
                suma += item.subtotal();
            }
        }
        return suma * (porcentaje / 100.0);
    }
}
