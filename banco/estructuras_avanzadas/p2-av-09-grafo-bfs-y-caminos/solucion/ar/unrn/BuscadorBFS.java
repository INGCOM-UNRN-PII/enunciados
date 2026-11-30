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

public class BuscadorBFS<T> {
    private final Map<T, Set<T>> ady = new HashMap<>();

    public void agregarVertice(T v) {
        if (v == null) {
            throw new IllegalArgumentException("El vértice no puede ser nulo");
        }
        ady.putIfAbsent(v, new LinkedHashSet<>());
    }

    public void agregarArista(T u, T v) {
        if (u == null || v == null) {
            throw new IllegalArgumentException("Vértices no pueden ser nulos");
        }
        agregarVertice(u);
        agregarVertice(v);
        ady.get(u).add(v);
        ady.get(v).add(u);
    }

    public List<T> recorrerBFS(T origen) {
        if (!ady.containsKey(origen)) {
            throw new IllegalArgumentException("Origen inexistente");
        }
        List<T> orden = new ArrayList<>();
        Set<T> visitados = new HashSet<>();
        Queue<T> cola = new ArrayDeque<>();

        visitados.add(origen);
        cola.add(origen);
        while (!cola.isEmpty()) {
            T actual = cola.poll();
            orden.add(actual);
            for (T vecino : ady.get(actual)) {
                if (visitados.add(vecino)) {
                    cola.add(vecino);
                }
            }
        }
        return orden;
    }

    public List<T> caminoMasCorto(T origen, T destino) {
        if (!ady.containsKey(origen) || !ady.containsKey(destino)) {
            throw new IllegalArgumentException("Vértice inexistente");
        }
        if (origen.equals(destino)) {
            return List.of(origen);
        }
        Map<T, T> padre = new HashMap<>();
        Set<T> visitados = new HashSet<>();
        Queue<T> cola = new ArrayDeque<>();

        visitados.add(origen);
        cola.add(origen);
        boolean encontrado = false;

        while (!cola.isEmpty() && !encontrado) {
            T actual = cola.poll();
            for (T vecino : ady.get(actual)) {
                if (visitados.add(vecino)) {
                    padre.put(vecino, actual);
                    if (vecino.equals(destino)) {
                        encontrado = true;
                        break;
                    }
                    cola.add(vecino);
                }
            }
        }
        if (!encontrado) {
            return List.of();
        }
        List<T> camino = new ArrayList<>();
        for (T paso = destino; paso != null; paso = padre.get(paso)) {
            camino.add(paso);
        }
        Collections.reverse(camino);
        return camino;
    }

    public int distanciaMinima(T origen, T destino) {
        List<T> camino = caminoMasCorto(origen, destino);
        return camino.isEmpty() ? -1 : camino.size() - 1;
    }
}
