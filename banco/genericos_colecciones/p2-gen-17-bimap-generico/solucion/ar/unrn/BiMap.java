package ar.unrn;

import java.util.HashMap;
import java.util.Map;

public class BiMap<K, V> {
    private final Map<K, V> forward = new HashMap<>();
    private final Map<V, K> backward = new HashMap<>();

    public void put(K clave, V valor) {
        if (clave == null || valor == null) {
            throw new IllegalArgumentException("Clave y valor no pueden ser nulos");
        }
        K existenteParaValor = backward.get(valor);
        if (existenteParaValor != null && !existenteParaValor.equals(clave)) {
            throw new IllegalArgumentException("El valor ya está asociado a otra clave");
        }
        V valorAnterior = forward.get(clave);
        if (valorAnterior != null) {
            backward.remove(valorAnterior);
        }
        forward.put(clave, valor);
        backward.put(valor, clave);
    }

    public V getByKey(K clave) {
        return forward.get(clave);
    }

    public K getByValue(V valor) {
        return backward.get(valor);
    }

    public V removeByKey(K clave) {
        V valor = forward.remove(clave);
        if (valor != null) {
            backward.remove(valor);
        }
        return valor;
    }

    public K removeByValue(V valor) {
        K clave = backward.remove(valor);
        if (clave != null) {
            forward.remove(clave);
        }
        return clave;
    }

    public boolean containsKey(K clave) {
        return forward.containsKey(clave);
    }

    public boolean containsValue(V valor) {
        return backward.containsKey(valor);
    }

    public int size() {
        return forward.size();
    }

    public BiMap<V, K> inverse() {
        BiMap<V, K> inv = new BiMap<>();
        for (Map.Entry<K, V> e : forward.entrySet()) {
            inv.put(e.getValue(), e.getKey());
        }
        return inv;
    }
}
