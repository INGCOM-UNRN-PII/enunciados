package ar.unrn;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class Bag<T> implements Iterable<T> {
    private final Map<T, Integer> frecuencias = new LinkedHashMap<>();
    private int total = 0;

    public void agregar(T elemento) {
        agregar(elemento, 1);
    }

    public void agregar(T elemento, int cantidad) {
        if (elemento == null || cantidad < 1) {
            throw new IllegalArgumentException("Elemento no nulo y cantidad >= 1");
        }
        frecuencias.put(elemento, frecuencias.getOrDefault(elemento, 0) + cantidad);
        total += cantidad;
    }

    public boolean quitar(T elemento) {
        if (elemento == null) {
            return false;
        }
        Integer freq = frecuencias.get(elemento);
        if (freq == null) {
            return false;
        }
        if (freq == 1) {
            frecuencias.remove(elemento);
        } else {
            frecuencias.put(elemento, freq - 1);
        }
        total--;
        return true;
    }

    public int contar(T elemento) {
        if (elemento == null) return 0;
        return frecuencias.getOrDefault(elemento, 0);
    }

    public Set<T> elementosUnicos() {
        return Collections.unmodifiableSet(frecuencias.keySet());
    }

    public Optional<T> masFrecuente() {
        T mejor = null;
        int max = 0;
        for (Map.Entry<T, Integer> e : frecuencias.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                mejor = e.getKey();
            }
        }
        return Optional.ofNullable(mejor);
    }

    public int totalElementos() {
        return total;
    }

    @Override
    public Iterator<T> iterator() {
        List<T> expandida = new ArrayList<>(total);
        for (Map.Entry<T, Integer> e : frecuencias.entrySet()) {
            for (int i = 0; i < e.getValue(); i++) {
                expandida.add(e.getKey());
            }
        }
        return Collections.unmodifiableList(expandida).iterator();
    }
}
