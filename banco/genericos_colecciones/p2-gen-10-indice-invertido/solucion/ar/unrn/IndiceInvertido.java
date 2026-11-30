package ar.unrn;

import java.util.*;

public class IndiceInvertido<K, V> {
    private final Map<K, Set<V>> indice = new HashMap<>();

    public void indexar(K clave, V valor) {
        Objects.requireNonNull(clave);
        Objects.requireNonNull(valor);
        indice.computeIfAbsent(clave, k -> new LinkedHashSet<>()).add(valor);
    }

    public Set<V> buscar(K clave) {
        Set<V> encontrados = indice.get(clave);
        return encontrados == null ? Set.of() : Set.copyOf(encontrados);
    }

    public Set<V> buscarTodas(Collection<K> claves) {
        Objects.requireNonNull(claves);
        if (claves.isEmpty()) return Set.of();

        Iterator<K> it = claves.iterator();
        Set<V> resultado = new LinkedHashSet<>(buscar(it.next()));
        while (it.hasNext() && !resultado.isEmpty()) {
            resultado.retainAll(buscar(it.next()));
        }
        return Set.copyOf(resultado);
    }
}
