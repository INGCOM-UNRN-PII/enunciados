package ar.unrn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AnalizadorComponentes<T> {
    private final Map<T, Set<T>> ady = new HashMap<>();

    public void agregarVertice(T v) {
        if (v == null) {
            throw new IllegalArgumentException("El vértice no puede ser nulo");
        }
        ady.putIfAbsent(v, new LinkedHashSet<>());
    }

    public void agregarArista(T u, T v) {
        if (u == null || v == null) {
            throw new IllegalArgumentException("Los vértices no pueden ser nulos");
        }
        agregarVertice(u);
        agregarVertice(v);
        ady.get(u).add(v);
        ady.get(v).add(u);
    }

    public List<T> recorrerDFS(T origen) {
        if (!ady.containsKey(origen)) {
            throw new IllegalArgumentException("El vértice origen no existe");
        }
        List<T> orden = new ArrayList<>();
        Set<T> visitados = new HashSet<>();
        dfs(origen, visitados, orden);
        return orden;
    }

    private void dfs(T actual, Set<T> visitados, List<T> orden) {
        visitados.add(actual);
        orden.add(actual);
        for (T vecino : ady.get(actual)) {
            if (!visitados.contains(vecino)) {
                dfs(vecino, visitados, orden);
            }
        }
    }

    public List<Set<T>> componentesConexas() {
        List<Set<T>> componentes = new ArrayList<>();
        Set<T> visitados = new HashSet<>();
        for (T v : ady.keySet()) {
            if (!visitados.contains(v)) {
                List<T> comp = new ArrayList<>();
                dfs(v, visitados, comp);
                componentes.add(new HashSet<>(comp));
            }
        }
        return componentes;
    }

    public int contarComponentes() {
        return componentesConexas().size();
    }

    public boolean esConexo() {
        return contarComponentes() == 1;
    }
}
