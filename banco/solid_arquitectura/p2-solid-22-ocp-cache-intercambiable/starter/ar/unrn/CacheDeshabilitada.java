package ar.unrn;

import java.util.Optional;

public class CacheDeshabilitada<K, V> implements ProveedorCache<K, V> {
    @Override
    public Optional<V> obtener(K clave) { throw new UnsupportedOperationException("Completar"); }
    @Override
    public void guardar(K clave, V valor) { throw new UnsupportedOperationException("Completar"); }
    @Override
    public void invalidar(K clave) { throw new UnsupportedOperationException("Completar"); }
}
