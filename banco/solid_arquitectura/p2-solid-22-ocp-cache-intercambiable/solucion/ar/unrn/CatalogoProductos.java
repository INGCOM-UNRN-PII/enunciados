package ar.unrn;

import java.util.Objects;
import java.util.Optional;

public class CatalogoProductos {
    private final OrigenProductos origen;
    private final ProveedorCache<String, String> cache;

    public CatalogoProductos(OrigenProductos origen, ProveedorCache<String, String> cache) {
        this.origen = Objects.requireNonNull(origen);
        this.cache = Objects.requireNonNull(cache);
    }

    public Optional<String> obtenerNombre(String sku) {
        Optional<String> enCache = cache.obtener(sku);
        if (enCache.isPresent()) {
            return enCache;
        }
        Optional<String> desdeOrigen = origen.buscarNombre(sku);
        desdeOrigen.ifPresent(nombre -> cache.guardar(sku, nombre));
        return desdeOrigen;
    }

    public void invalidarSku(String sku) {
        cache.invalidar(sku);
    }
}
