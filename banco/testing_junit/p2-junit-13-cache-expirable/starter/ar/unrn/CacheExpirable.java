package ar.unrn;

import java.time.Duration;
import java.util.Optional;

public class CacheExpirable<K, V> {
    public CacheExpirable(Duration ttl, Reloj reloj) {
        throw new UnsupportedOperationException("Completar");
    }

    public void guardar(K clave, V valor) {
        throw new UnsupportedOperationException("Completar");
    }

    public Optional<V> obtener(K clave) {
        throw new UnsupportedOperationException("Completar");
    }
}
