package ar.unrn;

import java.util.Optional;

public interface ProveedorCache<K, V> {
    Optional<V> obtener(K clave);
    void guardar(K clave, V valor);
    void invalidar(K clave);
}
