package ar.unrn;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GrafoNoDirigido<T> {
    private final Map<T, Set<T>> ady = new HashMap<>();
    private int aristas = 0;

    public boolean agregarVertice(T v) {
        if (v == null) {
            throw new IllegalArgumentException("El vértice no puede ser nulo");
        }
        if (ady.containsKey(v)) {
            return false;
        }
        ady.put(v, new HashSet<>());
        return true;
    }

    public boolean agregarArista(T u, T v) {
        if (u == null || v == null || u.equals(v)) {
            throw new IllegalArgumentException("Vértices inválidos o lazo no permitido");
        }
        agregarVertice(u);
        agregarVertice(v);
        boolean agregada = ady.get(u).add(v);
        if (agregada) {
            ady.get(v).add(u);
            aristas++;
        }
        return agregada;
    }

    public boolean eliminarArista(T u, T v) {
        if (u == null || v == null || !ady.containsKey(u) || !ady.containsKey(v)) {
            return false;
        }
        boolean removida = ady.get(u).remove(v);
        if (removida) {
            ady.get(v).remove(u);
            aristas--;
        }
        return removida;
    }

    public boolean sonAdyacentes(T u, T v) {
        return u != null && v != null && ady.containsKey(u) && ady.get(u).contains(v);
    }

    public Set<T> vecinos(T v) {
        Set<T> set = ady.get(v);
        if (set == null) {
            throw new IllegalArgumentException("El vértice no existe: " + v);
        }
        return Collections.unmodifiableSet(new HashSet<>(set));
    }

    public int grado(T v) {
        return vecinos(v).size();
    }

    public int cantidadVertices() {
        return ady.size();
    }

    public int cantidadAristas() {
        return aristas;
    }
}
