package ar.unrn;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class GrafoSimple<V> {
    private final Map<V, Set<V>> adyacencia = new HashMap<>();

    public boolean agregarVertice(V v) {
        if (v == null) {
            throw new IllegalArgumentException("El vértice no puede ser nulo");
        }
        if (adyacencia.containsKey(v)) {
            return false;
        }
        adyacencia.put(v, new LinkedHashSet<>());
        return true;
    }

    public void agregarArista(V origen, V destino) {
        if (origen == null || destino == null || origen.equals(destino)) {
            throw new IllegalArgumentException("Vértices nulos o lazo no permitido");
        }
        if (!adyacencia.containsKey(origen) || !adyacencia.containsKey(destino)) {
            throw new IllegalStateException("Ambos vértices deben existir en el grafo");
        }
        adyacencia.get(origen).add(destino);
        adyacencia.get(destino).add(origen);
    }

    public boolean eliminarArista(V origen, V destino) {
        if (origen == null || destino == null) {
            return false;
        }
        Set<V> adyO = adyacencia.get(origen);
        Set<V> adyD = adyacencia.get(destino);
        if (adyO == null || adyD == null) {
            return false;
        }
        boolean removed = adyO.remove(destino);
        adyD.remove(origen);
        return removed;
    }

    public Set<V> adyacentes(V v) {
        Set<V> set = adyacencia.get(v);
        if (set == null) {
            throw new IllegalStateException("El vértice no existe");
        }
        return Collections.unmodifiableSet(new LinkedHashSet<>(set));
    }

    public int grado(V v) {
        return adyacentes(v).size();
    }

    public boolean contieneVertice(V v) {
        return v != null && adyacencia.containsKey(v);
    }

    public boolean existeArista(V a, V b) {
        if (a == null || b == null) return false;
        Set<V> set = adyacencia.get(a);
        return set != null && set.contains(b);
    }

    public List<V> recorridoBfs(V inicio) {
        if (inicio == null || !adyacencia.containsKey(inicio)) {
            throw new IllegalStateException("El vértice de inicio no existe");
        }
        List<V> orden = new ArrayList<>();
        Set<V> visitados = new HashSet<>();
        Queue<V> cola = new ArrayDeque<>();
        visitados.add(inicio);
        cola.add(inicio);
        while (!cola.isEmpty()) {
            V actual = cola.poll();
            orden.add(actual);
            for (V vecino : adyacencia.get(actual)) {
                if (visitados.add(vecino)) {
                    cola.add(vecino);
                }
            }
        }
        return orden;
    }
}
