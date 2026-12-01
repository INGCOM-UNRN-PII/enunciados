package ar.unrn;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class ColeccionesUtil {
    public static <T, K> Map<K, List<T>> agruparPor(
            Collection<T> elementos, Function<? super T, ? extends K> clasificador) {
        if (elementos == null || clasificador == null) {
            throw new IllegalArgumentException("Elementos y clasificador son obligatorios");
        }
        Map<K, List<T>> resultado = new LinkedHashMap<>();
        for (T elem : elementos) {
            K clave = clasificador.apply(elem);
            resultado.computeIfAbsent(clave, k -> new ArrayList<>()).add(elem);
        }
        return resultado;
    }

    public static <T> Map<Boolean, List<T>> particionar(
            Collection<T> elementos, Predicate<? super T> predicado) {
        if (elementos == null || predicado == null) {
            throw new IllegalArgumentException("Elementos y predicado son obligatorios");
        }
        Map<Boolean, List<T>> resultado = new HashMap<>();
        resultado.put(Boolean.TRUE, new ArrayList<>());
        resultado.put(Boolean.FALSE, new ArrayList<>());
        for (T elem : elementos) {
            resultado.get(predicado.test(elem)).add(elem);
        }
        return resultado;
    }

    public static <T, K, V> Map<K, V> reducirPorClave(
            Collection<T> elementos,
            Function<? super T, ? extends K> extractorClave,
            V identidad,
            BiFunction<V, ? super T, V> acumulador) {
        if (elementos == null || extractorClave == null || acumulador == null) {
            throw new IllegalArgumentException("Parámetros nulos no permitidos");
        }
        Map<K, V> resultado = new LinkedHashMap<>();
        for (T elem : elementos) {
            K clave = extractorClave.apply(elem);
            V actual = resultado.getOrDefault(clave, identidad);
            resultado.put(clave, acumulador.apply(actual, elem));
        }
        return resultado;
    }
}
