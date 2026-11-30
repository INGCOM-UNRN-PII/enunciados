package ar.unrn;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class OrdenTopologico<T> {
    private final Map<T, Set<T>> ady = new HashMap<>();
    private final Map<T, Integer> gradoEntrada = new HashMap<>();

    public void agregarVertice(T v) {
        if (v == null) {
            throw new IllegalArgumentException("El vértice no puede ser nulo");
        }
        ady.putIfAbsent(v, new LinkedHashSet<>());
        gradoEntrada.putIfAbsent(v, 0);
    }

    public void agregarDependencia(T requisito, T dependiente) {
        if (requisito == null || dependiente == null) {
            throw new IllegalArgumentException("Los vértices no pueden ser nulos");
        }
        agregarVertice(requisito);
        agregarVertice(dependiente);
        if (ady.get(requisito).add(dependiente)) {
            gradoEntrada.put(dependiente, gradoEntrada.get(dependiente) + 1);
        }
    }

    public List<T> ordenar() {
        Map<T, Integer> grados = new HashMap<>(gradoEntrada);
        Queue<T> cola = new ArrayDeque<>();
        for (Map.Entry<T, Integer> e : grados.entrySet()) {
            if (e.getValue() == 0) {
                cola.add(e.getKey());
            }
        }

        List<T> resultado = new ArrayList<>(ady.size());
        while (!cola.isEmpty()) {
            T actual = cola.poll();
            resultado.add(actual);
            for (T dep : ady.get(actual)) {
                int nuevoGrado = grados.get(dep) - 1;
                grados.put(dep, nuevoGrado);
                if (nuevoGrado == 0) {
                    cola.add(dep);
                }
            }
        }

        if (resultado.size() != ady.size()) {
            throw new IllegalStateException("Existe una dependencia cíclica");
        }
        return resultado;
    }
}
