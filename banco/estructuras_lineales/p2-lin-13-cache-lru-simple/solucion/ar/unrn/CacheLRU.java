package ar.unrn;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CacheLRU<K, V> {
    private static class Nodo<K, V> {
        final K clave;
        V valor;
        Nodo<K, V> anterior;
        Nodo<K, V> siguiente;

        Nodo(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private final int capacidad;
    private final Map<K, Nodo<K, V>> mapa;
    private final Nodo<K, V> cabeza;
    private final Nodo<K, V> cola;

    public CacheLRU(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
        this.mapa = new HashMap<>();
        this.cabeza = new Nodo<>(null, null);
        this.cola = new Nodo<>(null, null);
        this.cabeza.siguiente = this.cola;
        this.cola.anterior = this.cabeza;
    }

    public Optional<V> obtener(K clave) {
        if (clave == null) {
            return Optional.empty();
        }
        Nodo<K, V> nodo = mapa.get(clave);
        if (nodo == null) {
            return Optional.empty();
        }
        moverAlFrente(nodo);
        return Optional.of(nodo.valor);
    }

    public void poner(K clave, V valor) {
        if (clave == null || valor == null) {
            throw new IllegalArgumentException("Clave y valor son obligatorios");
        }
        Nodo<K, V> existente = mapa.get(clave);
        if (existente != null) {
            existente.valor = valor;
            moverAlFrente(existente);
            return;
        }
        if (mapa.size() == capacidad) {
            Nodo<K, V> lru = cola.anterior;
            desenlazar(lru);
            mapa.remove(lru.clave);
        }
        Nodo<K, V> nuevo = new Nodo<>(clave, valor);
        insertarAlFrente(nuevo);
        mapa.put(clave, nuevo);
    }

    public boolean contiene(K clave) {
        return clave != null && mapa.containsKey(clave);
    }

    public int tamanio() {
        return mapa.size();
    }

    private void moverAlFrente(Nodo<K, V> nodo) {
        desenlazar(nodo);
        insertarAlFrente(nodo);
    }

    private void insertarAlFrente(Nodo<K, V> nodo) {
        nodo.siguiente = cabeza.siguiente;
        nodo.anterior = cabeza;
        cabeza.siguiente.anterior = nodo;
        cabeza.siguiente = nodo;
    }

    private void desenlazar(Nodo<K, V> nodo) {
        nodo.anterior.siguiente = nodo.siguiente;
        nodo.siguiente.anterior = nodo.anterior;
    }
}
