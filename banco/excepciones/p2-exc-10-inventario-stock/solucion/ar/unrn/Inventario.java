package ar.unrn;

import java.util.HashMap;
import java.util.Map;

public class Inventario {
    private final Map<String, Integer> stock = new HashMap<>();

    public void agregar(String sku, int cantidad) {
        if (sku == null || sku.isBlank() || cantidad <= 0) {
            throw new IllegalArgumentException("SKU o cantidad inválida");
        }
        stock.put(sku.trim(), stock.getOrDefault(sku.trim(), 0) + cantidad);
    }

    public void descontar(String sku, int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad debe ser positiva");
        }
        int disponible = stockDe(sku);
        if (cantidad > disponible) {
            throw new StockInsuficienteException(disponible, cantidad);
        }
        stock.put(sku.trim(), disponible - cantidad);
    }

    public int stockDe(String sku) {
        if (sku == null || !stock.containsKey(sku.trim())) {
            throw new ProductoNoEncontradoException("SKU no encontrado: " + sku);
        }
        return stock.get(sku.trim());
    }
}
