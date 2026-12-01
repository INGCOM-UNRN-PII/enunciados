package ar.unrn;

import java.util.Optional;
import java.util.function.LongSupplier;

public class CacheExpirable<K, V> {
    public CacheExpirable(LongSupplier relojMillis) {
        throw new UnsupportedOperationException("Completar");
    }

    public void put(K clave, V valor, long ttlMillis) {
        throw new UnsupportedOperationException("Completar");
    }

    public Optional<V> get(K clave) {
        throw new UnsupportedOperationException("Completar");
    }

    public int limpiarExpirados() {
        throw new UnsupportedOperationException("Completar");
    }

    public int size() {
        throw new UnsupportedOperationException("Completar");
    }
}
