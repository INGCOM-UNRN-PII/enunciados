package ar.unrn;

import java.util.Objects;
import java.util.Optional;

public class TablaHashLineal<K, V> {
    private static final class Celda<K, V> {
        K clave;
        V valor;
        boolean borrada;

        Celda(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
            this.borrada = false;
        }
    }

    private Celda<K, V>[] tabla;
    private int cantidad;
    private int ocupadasConBorradas;

    @SuppressWarnings("unchecked")
    public TablaHashLineal() {
        this.tabla = (Celda<K, V>[]) new Celda[8];
    }

    public void poner(K clave, V valor) {
        if (clave == null || valor == null) {
            throw new IllegalArgumentException("Clave y valor son obligatorios");
        }
        if ((double) (ocupadasConBorradas + 1) / tabla.length > 0.6) {
            rehash(tabla.length * 2);
        }
        int cap = tabla.length;
        int idx = indice(clave, cap);
        int primerBorrado = -1;

        for (int i = 0; i < cap; i++) {
            int pos = (idx + i) % cap;
            Celda<K, V> celda = tabla[pos];
            if (celda == null) {
                int destino = (primerBorrado != -1) ? primerBorrado : pos;
                if (primerBorrado == -1) {
                    ocupadasConBorradas++;
                }
                tabla[destino] = new Celda<>(clave, valor);
                cantidad++;
                return;
            }
            if (celda.borrada) {
                if (primerBorrado == -1) {
                    primerBorrado = pos;
                }
            } else if (Objects.equals(celda.clave, clave)) {
                celda.valor = valor;
                return;
            }
        }
    }

    public Optional<V> obtener(K clave) {
        if (clave == null) return Optional.empty();
        int cap = tabla.length;
        int idx = indice(clave, cap);
        for (int i = 0; i < cap; i++) {
            int pos = (idx + i) % cap;
            Celda<K, V> celda = tabla[pos];
            if (celda == null) {
                return Optional.empty();
            }
            if (!celda.borrada && Objects.equals(celda.clave, clave)) {
                return Optional.of(celda.valor);
            }
        }
        return Optional.empty();
    }

    public boolean eliminar(K clave) {
        if (clave == null) return false;
        int cap = tabla.length;
        int idx = indice(clave, cap);
        for (int i = 0; i < cap; i++) {
            int pos = (idx + i) % cap;
            Celda<K, V> celda = tabla[pos];
            if (celda == null) {
                return false;
            }
            if (!celda.borrada && Objects.equals(celda.clave, clave)) {
                celda.borrada = true;
                celda.clave = null;
                celda.valor = null;
                cantidad--;
                return true;
            }
        }
        return false;
    }

    public int tamanio() {
        return cantidad;
    }

    public double factorDeCarga() {
        return (double) cantidad / tabla.length;
    }

    private int indice(K clave, int cap) {
        return (clave.hashCode() & 0x7fffffff) % cap;
    }

    @SuppressWarnings("unchecked")
    private void rehash(int nuevaCap) {
        Celda<K, V>[] vieja = tabla;
        tabla = (Celda<K, V>[]) new Celda[nuevaCap];
        cantidad = 0;
        ocupadasConBorradas = 0;
        for (Celda<K, V> celda : vieja) {
            if (celda != null && !celda.borrada) {
                poner(celda.clave, celda.valor);
            }
        }
    }
}
