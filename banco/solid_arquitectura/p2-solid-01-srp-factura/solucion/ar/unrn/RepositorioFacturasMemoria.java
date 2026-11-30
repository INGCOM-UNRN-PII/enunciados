package ar.unrn;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioFacturasMemoria implements RepositorioFacturas {
    private final Map<String, Factura> almacen = new LinkedHashMap<>();

    @Override
    public void guardar(Factura factura) {
        if (factura == null) {
            throw new IllegalArgumentException("La factura no puede ser nula");
        }
        if (almacen.containsKey(factura.numero())) {
            throw new IllegalStateException("Ya existe una factura con número " + factura.numero());
        }
        almacen.put(factura.numero(), factura);
    }

    @Override
    public Optional<Factura> buscarPorNumero(String numero) {
        if (numero == null) return Optional.empty();
        return Optional.ofNullable(almacen.get(numero));
    }

    @Override
    public List<Factura> listarTodas() {
        return List.copyOf(new ArrayList<>(almacen.values()));
    }
}
