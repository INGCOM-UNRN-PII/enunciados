package ar.unrn;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CacheMemoria<K, V> implements ProveedorCache<K, V> {
    private final Map<K, V> datos = new HashMap<>();

    @Override
    public Optional<V> obtener(K clave) {
        return Optional.ofNullable(datos.get(clave));
    }

    @Override
    public void guardar(K clave, V valor) {
        datos.put(clave, valor);
    }

    @Override
    public void invalidar(K clave) {
        datos.remove(clave);
    }
}
