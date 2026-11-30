package ar.unrn;

import java.util.List;

public class Factura {
    private final String numero;
    private final String cliente;
    private final List<ItemFactura> items;

    public Factura(String numero, String cliente, List<ItemFactura> items) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("El número de factura es obligatorio");
        }
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("La factura debe tener al menos un ítem");
        }
        this.numero = numero;
        this.cliente = cliente;
        this.items = List.copyOf(items);
    }

    public String numero() { return numero; }
    public String cliente() { return cliente; }
    public List<ItemFactura> items() { return items; }

    public double subtotalSinImpuestos() {
        return items.stream().mapToDouble(ItemFactura::subtotal).sum();
    }
}
