package ar.unrn;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class OrdenadorGenerico {
    public static <T> Comparator<T> encadenar(List<Comparator<T>> comparadores) {
        if (comparadores == null || comparadores.isEmpty()) {
            throw new IllegalArgumentException("Se requiere al menos un comparador");
        }
        Comparator<T> combinado = null;
        for (Comparator<T> cmp : comparadores) {
            if (cmp == null) {
                throw new IllegalArgumentException("Ningún comparador puede ser nulo");
            }
            combinado = (combinado == null) ? cmp : combinado.thenComparing(cmp);
        }
        return combinado;
    }

    public static <T> List<T> ordenar(Collection<T> elementos, Comparator<? super T> comparador) {
        if (elementos == null || comparador == null) {
            throw new IllegalArgumentException("Elementos y comparador son obligatorios");
        }
        List<T> copia = new ArrayList<>(elementos);
        copia.sort(comparador);
        return copia;
    }

    public static <T> List<T> topN(Collection<T> elementos, int n, Comparator<? super T> comparador) {
        if (n < 0) {
            throw new IllegalArgumentException("n no puede ser negativo");
        }
        List<T> ordenados = ordenar(elementos, comparador);
        int limite = Math.min(n, ordenados.size());
        return new ArrayList<>(ordenados.subList(0, limite));
    }
}
