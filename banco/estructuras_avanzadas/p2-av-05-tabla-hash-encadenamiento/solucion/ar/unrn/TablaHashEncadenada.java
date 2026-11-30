package ar.unrn;

import java.util.Objects;
import java.util.Optional;

public class TablaHashEncadenada<K, V> {
    private static class Entrada<K, V> {
        final K clave;
        V valor;
        Entrada<K, V> siguiente;

        Entrada(K clave, V valor, Entrada<K, V> siguiente) {
            this.clave = clave;
            this.valor = valor;
            this.siguiente = siguiente;
        }
    }

    private Entrada<K, V>[] cubetas;
    private int cantidad;

    @SuppressWarnings("unchecked")
    public TablaHashEncadenada() {
        this.cubetas = (Entrada<K, V>[]) new Entrada[8];
        this.cantidad = 0;
    }

    public void poner(K clave, V valor) {
        if (clave == null || valor == null) {
            throw new IllegalArgumentException("Clave y valor no pueden ser nulos");
        }
        int idx = indice(clave, cubetas.length);
        Entrada<K, V> actual = cubetas[idx];
        while (actual != null) {
            if (Objects.equals(actual.clave, clave)) {
                actual.valor = valor;
                return;
            }
            actual = actual.siguiente;
        }
        cubetas[idx] = new Entrada<>(clave, valor, cubetas[idx]);
        cantidad++;
        if ((double) cantidad / cubetas.length > 0.75) {
            rehash();
        }
    }

    public Optional<V> obtener(K clave) {
        if (clave == null) {
            return Optional.empty();
        }
        int idx = indice(clave, cubetas.length);
        Entrada<K, V> actual = cubetas[idx];
        while (actual != null) {
            if (Objects.equals(actual.clave, clave)) {
                return Optional.of(actual.valor);
            }
            actual = actual.siguiente;
        }
        return Optional.empty();
    }

    public boolean eliminar(K clave) {
        if (clave == null) {
            return false;
        }
        int idx = indice(clave, cubetas.length);
        Entrada<K, V> actual = cubetas[idx];
        Entrada<K, V> anterior = null;
        while (actual != null) {
            if (Objects.equals(actual.clave, clave)) {
                if (anterior == null) {
                    cubetas[idx] = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                cantidad--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    public boolean contiene(K clave) {
        return obtener(clave).isPresent();
    }

    public int tamanio() {
        return cantidad;
    }

    public int capacidadActual() {
        return cubetas.length;
    }

    private int indice(K clave, int cap) {
        return (clave.hashCode() & 0x7fffffff) % cap;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        Entrada<K, V>[] viejas = cubetas;
        cubetas = (Entrada<K, V>[]) new Entrada[viejas.length * 2];
        for (Entrada<K, V> cabeza : viejas) {
            Entrada<K, V> actual = cabeza;
            while (actual != null) {
                Entrada<K, V> sig = actual.siguiente;
                int idx = indice(actual.clave, cubetas.length);
                actual.siguiente = cubetas[idx];
                cubetas[idx] = actual;
                actual = sig;
            }
        }
    }
}
