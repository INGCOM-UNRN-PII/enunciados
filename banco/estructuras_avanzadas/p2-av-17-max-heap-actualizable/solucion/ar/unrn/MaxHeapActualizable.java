package ar.unrn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class MaxHeapActualizable<K> {

    private static final class Entrada<K> {
        final K clave;
        int prioridad;

        Entrada(K clave, int prioridad) {
            this.clave = clave;
            this.prioridad = prioridad;
        }
    }

    private final List<Entrada<K>> heap = new ArrayList<>();
    private final Map<K, Integer> posiciones = new HashMap<>();

    public void insertar(K clave, int prioridad) {
        if (clave == null || posiciones.containsKey(clave)) {
            throw new IllegalArgumentException("Clave nula o duplicada");
        }
        Entrada<K> nueva = new Entrada<>(clave, prioridad);
        heap.add(nueva);
        int idx = heap.size() - 1;
        posiciones.put(clave, idx);
        subir(idx);
    }

    public void actualizarPrioridad(K clave, int nuevaPrioridad) {
        if (clave == null || !posiciones.containsKey(clave)) {
            throw new NoSuchElementException("Clave inexistente");
        }
        int idx = posiciones.get(clave);
        int anterior = heap.get(idx).prioridad;
        heap.get(idx).prioridad = nuevaPrioridad;
        if (nuevaPrioridad > anterior) {
            subir(idx);
        } else if (nuevaPrioridad < anterior) {
            bajar(idx);
        }
    }

    public K extraerMaximo() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap vacío");
        }
        K max = heap.get(0).clave;
        posiciones.remove(max);
        int ultimo = heap.size() - 1;
        if (ultimo > 0) {
            Entrada<K> movida = heap.get(ultimo);
            heap.set(0, movida);
            posiciones.put(movida.clave, 0);
        }
        heap.remove(ultimo);
        if (!heap.isEmpty()) {
            bajar(0);
        }
        return max;
    }

    public K verMaximo() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap vacío");
        }
        return heap.get(0).clave;
    }

    public boolean contiene(K clave) {
        return clave != null && posiciones.containsKey(clave);
    }

    public int tamanio() {
        return heap.size();
    }

    private void subir(int i) {
        while (i > 0) {
            int padre = (i - 1) / 2;
            if (heap.get(i).prioridad <= heap.get(padre).prioridad) {
                break;
            }
            intercambiar(i, padre);
            i = padre;
        }
    }

    private void bajar(int i) {
        int n = heap.size();
        while (true) {
            int izq = 2 * i + 1;
            int der = 2 * i + 2;
            int mayor = i;
            if (izq < n && heap.get(izq).prioridad > heap.get(mayor).prioridad) {
                mayor = izq;
            }
            if (der < n && heap.get(der).prioridad > heap.get(mayor).prioridad) {
                mayor = der;
            }
            if (mayor == i) {
                break;
            }
            intercambiar(i, mayor);
            i = mayor;
        }
    }

    private void intercambiar(int i, int j) {
        Entrada<K> ei = heap.get(i);
        Entrada<K> ej = heap.get(j);
        heap.set(i, ej);
        heap.set(j, ei);
        posiciones.put(ej.clave, i);
        posiciones.put(ei.clave, j);
    }
}
