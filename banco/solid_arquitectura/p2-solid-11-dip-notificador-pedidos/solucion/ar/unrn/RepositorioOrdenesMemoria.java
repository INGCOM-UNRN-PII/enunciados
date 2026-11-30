package ar.unrn;

import java.util.*;

public class RepositorioOrdenesMemoria implements PuertoRepositorioOrdenes {
    private final Map<String, OrdenCompra> almacen = new HashMap<>();

    @Override
    public void guardar(OrdenCompra orden) {
        if (orden == null) throw new IllegalArgumentException("Orden nula");
        almacen.put(orden.id(), orden);
    }

    @Override
    public Optional<OrdenCompra> buscar(String id) {
        return Optional.ofNullable(almacen.get(id));
    }
}
