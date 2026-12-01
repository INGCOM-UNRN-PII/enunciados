package ar.unrn;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class OrdenadorGenerico {
    public static <T> Comparator<T> encadenar(List<Comparator<T>> comparadores) {
        throw new UnsupportedOperationException("Completar");
    }

    public static <T> List<T> ordenar(Collection<T> elementos, Comparator<? super T> comparador) {
        throw new UnsupportedOperationException("Completar");
    }

    public static <T> List<T> topN(Collection<T> elementos, int n, Comparator<? super T> comparador) {
        throw new UnsupportedOperationException("Completar");
    }
}
