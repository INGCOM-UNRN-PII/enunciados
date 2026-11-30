package ar.unrn;

import java.util.HashMap;
import java.util.Map;

public class MaquinaExpendedora {
    private static class Item {
        final int precio;
        int stock;
        Item(int precio, int stock) { this.precio = precio; this.stock = stock; }
    }

    private final Map<String, Item> productos = new HashMap<>();
    private int saldo = 0;

    public void cargarProducto(String codigo, int precioCentavos, int stock) {
        if (codigo == null || codigo.isBlank() || precioCentavos <= 0 || stock <= 0) {
            throw new IllegalArgumentException("Datos de producto inválidos");
        }
        productos.merge(codigo, new Item(precioCentavos, stock), (a, b) -> {
            a.stock += b.stock;
            return a;
        });
    }

    public void insertarMoneda(int centavos) {
        if (centavos <= 0) {
            throw new IllegalArgumentException("La moneda debe ser positiva");
        }
        saldo += centavos;
    }

    public int comprar(String codigo) {
        Item item = productos.get(codigo);
        if (item == null || item.stock <= 0) {
            throw new IllegalStateException("Producto sin stock o inexistente");
        }
        if (saldo < item.precio) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        item.stock--;
        int vuelto = saldo - item.precio;
        saldo = 0;
        return vuelto;
    }

    public int cancelarYDevolver() {
        int devolver = saldo;
        saldo = 0;
        return devolver;
    }
}
