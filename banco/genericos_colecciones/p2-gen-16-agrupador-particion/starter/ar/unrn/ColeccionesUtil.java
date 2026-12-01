package ar.unrn;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class ColeccionesUtil {
    public static <T, K> Map<K, List<T>> agruparPor(
            Collection<T> elementos, Function<? super T, ? extends K> clasificador) {
        throw new UnsupportedOperationException("Completar");
    }

    public static <T> Map<Boolean, List<T>> particionar(
            Collection<T> elementos, Predicate<? super T> predicado) {
        throw new UnsupportedOperationException("Completar");
    }

    public static <T, K, V> Map<K, V> reducirPorClave(
            Collection<T> elementos,
            Function<? super T, ? extends K> extractorClave,
            V identidad,
            BiFunction<V, ? super T, V> acumulador) {
        throw new UnsupportedOperationException("Completar");
    }
}
