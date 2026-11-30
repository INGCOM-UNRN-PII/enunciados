package ar.unrn;

import java.util.*;

public class MultiMapa<K, V> {
    private final Map<K, List<V>> mapa = new HashMap<>();

    public void agregar(K clave, V valor) {
        Objects.requireNonNull(clave);
        Objects.requireNonNull(valor);
        mapa.computeIfAbsent(clave, k -> new ArrayList<>()).add(valor);
    }

    public List<V> obtener(K clave) {
        List<V> lista = mapa.get(clave);
        return lista == null ? List.of() : List.copyOf(lista);
    }

    public boolean eliminar(K clave, V valor) {
        List<V> lista = mapa.get(clave);
        if (lista == null) return false;
        boolean eliminado = lista.remove(valor);
        if (lista.isEmpty()) {
            mapa.remove(clave);
        }
        return eliminado;
    }

    public Set<K> claves() {
        return Set.copyOf(mapa.keySet());
    }
}
