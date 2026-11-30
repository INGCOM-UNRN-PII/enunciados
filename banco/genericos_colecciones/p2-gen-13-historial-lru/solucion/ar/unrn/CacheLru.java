package ar.unrn;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class CacheLru<K, V> {
    private final Map<K, V> mapa;

    public CacheLru(int capacidadMaxima) {
        if (capacidadMaxima < 1) {
            throw new IllegalArgumentException("Capacidad mínima 1");
        }
        this.mapa = new LinkedHashMap<>(capacidadMaxima, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > capacidadMaxima;
            }
        };
    }

    public void poner(K clave, V valor) {
        Objects.requireNonNull(clave);
        Objects.requireNonNull(valor);
        mapa.put(clave, valor);
    }

    public Optional<V> obtener(K clave) {
        return Optional.ofNullable(mapa.get(clave));
    }

    public int tamanio() {
        return mapa.size();
    }
}
