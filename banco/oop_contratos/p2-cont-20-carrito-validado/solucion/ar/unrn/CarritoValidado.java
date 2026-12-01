package ar.unrn;

import java.util.HashMap;
import java.util.Map;

public class CarritoValidado {
    private final long topeMaximoCentavos;
    private final int maxProductosDistintos;
    private final Map<String, ProductoCatalogo> productos = new HashMap<>();
    private final Map<String, Integer> cantidades = new HashMap<>();

    public CarritoValidado(long topeMaximoCentavos, int maxProductosDistintos) {
        if (topeMaximoCentavos <= 0 || maxProductosDistintos <= 0) {
            throw new IllegalArgumentException("Tope y máximo de productos deben ser positivos");
        }
        this.topeMaximoCentavos = topeMaximoCentavos;
        this.maxProductosDistintos = maxProductosDistintos;
    }

    public void agregar(ProductoCatalogo producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("Producto válido y cantidad positiva son obligatorios");
        }
        String cod = producto.codigo();
        boolean esNuevo = !cantidades.containsKey(cod);
        if (esNuevo && cantidades.size() >= maxProductosDistintos) {
            throw new IllegalStateException("Se alcanzó el máximo de productos distintos");
        }
        long incremento = producto.precioCentavos() * cantidad;
        if (totalCentavos() + incremento > topeMaximoCentavos) {
            throw new IllegalStateException("Supera el tope máximo del carrito");
        }
        productos.put(cod, producto);
        cantidades.put(cod, cantidades.getOrDefault(cod, 0) + cantidad);
    }

    public void quitar(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }
        String cod = codigo.trim();
        if (!cantidades.containsKey(cod)) {
            throw new IllegalStateException("El producto no está en el carrito");
        }
        cantidades.remove(cod);
        productos.remove(cod);
    }

    public int cantidadDe(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            return 0;
        }
        return cantidades.getOrDefault(codigo.trim(), 0);
    }

    public long totalCentavos() {
        long total = 0;
        for (Map.Entry<String, Integer> e : cantidades.entrySet()) {
            total += productos.get(e.getKey()).precioCentavos() * e.getValue();
        }
        return total;
    }

    public Map<String, Integer> cantidadesPorCodigo() {
        return Map.copyOf(cantidades);
    }
}
