package ar.unrn;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Conjuntos {
    public static <T> Set<T> union(Set<? extends T> a, Set<? extends T> b) {
        Objects.requireNonNull(a);
        Objects.requireNonNull(b);
        Set<T> res = new LinkedHashSet<>(a);
        res.addAll(b);
        return Set.copyOf(res);
    }

    public static <T> Set<T> interseccion(Set<? extends T> a, Set<? extends T> b) {
        Objects.requireNonNull(a);
        Objects.requireNonNull(b);
        Set<T> res = new LinkedHashSet<>(a);
        res.retainAll(b);
        return Set.copyOf(res);
    }

    public static <T> Set<T> diferencia(Set<? extends T> a, Set<? extends T> b) {
        Objects.requireNonNull(a);
        Objects.requireNonNull(b);
        Set<T> res = new LinkedHashSet<>(a);
        res.removeAll(b);
        return Set.copyOf(res);
    }

    public static <T> Set<T> diferenciaSimetrica(Set<? extends T> a, Set<? extends T> b) {
        return union(diferencia(a, b), diferencia(b, a));
    }
}
