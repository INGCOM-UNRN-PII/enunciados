package ar.unrn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DetectorCiclosDirigido<T> {
    private enum Estado { NO_VISITADO, EN_PROCESO, VISITADO }

    private final Map<T, List<T>> ady = new HashMap<>();

    public void agregarVertice(T v) {
        if (v == null) {
            throw new IllegalArgumentException("El vértice no puede ser nulo");
        }
        ady.putIfAbsent(v, new ArrayList<>());
    }

    public void agregarArista(T origen, T destino) {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Origen y destino son obligatorios");
        }
        agregarVertice(origen);
        agregarVertice(destino);
        ady.get(origen).add(destino);
    }

    public boolean tieneCiclo() {
        Map<T, Estado> estados = new HashMap<>();
        for (T v : ady.keySet()) {
            estados.put(v, Estado.NO_VISITADO);
        }
        for (T v : ady.keySet()) {
            if (estados.get(v) == Estado.NO_VISITADO && dfsCiclo(v, estados)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfsCiclo(T actual, Map<T, Estado> estados) {
        estados.put(actual, Estado.EN_PROCESO);
        for (T vecino : ady.get(actual)) {
            Estado est = estados.get(vecino);
            if (est == Estado.EN_PROCESO) {
                return true;
            }
            if (est == Estado.NO_VISITADO && dfsCiclo(vecino, estados)) {
                return true;
            }
        }
        estados.put(actual, Estado.VISITADO);
        return false;
    }
}
