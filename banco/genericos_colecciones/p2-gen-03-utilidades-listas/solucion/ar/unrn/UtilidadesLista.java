package ar.unrn;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public class UtilidadesLista {
    public static <T> List<T> filtrar(List<T> lista, Predicate<? super T> predicado) {
        Objects.requireNonNull(lista);
        Objects.requireNonNull(predicado);
        List<T> res = new ArrayList<>();
        for (T e : lista) {
            if (predicado.test(e)) res.add(e);
        }
        return res;
    }

    public static <T, R> List<R> mapear(List<T> lista, Function<? super T, ? extends R> transformador) {
        Objects.requireNonNull(lista);
        Objects.requireNonNull(transformador);
        List<R> res = new ArrayList<>(lista.size());
        for (T e : lista) {
            res.add(transformador.apply(e));
        }
        return res;
    }

    public static <T> List<T> sinDuplicadosPreservandoOrden(List<T> lista) {
        Objects.requireNonNull(lista);
        return new ArrayList<>(new LinkedHashSet<>(lista));
    }
}
