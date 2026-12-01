package ar.unrn;

import java.util.Optional;

public class CacheDeshabilitada<K, V> implements ProveedorCache<K, V> {
    @Override
    public Optional<V> obtener(K clave) { return Optional.empty(); }
    @Override
    public void guardar(K clave, V valor) { }
    @Override
    public void invalidar(K clave) { }
}
