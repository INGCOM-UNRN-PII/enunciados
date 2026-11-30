package ar.unrn;

import java.util.Objects;

public final class Par<K, V> {
    private final K primero;
    private final V segundo;

    private Par(K primero, V segundo) {
        if (primero == null || segundo == null) {
            throw new IllegalArgumentException("Ningún elemento del par puede ser nulo");
        }
        this.primero = primero;
        this.segundo = segundo;
    }

    public static <K, V> Par<K, V> de(K primero, V segundo) {
        return new Par<>(primero, segundo);
    }

    public K primero() { return primero; }
    public V segundo() { return segundo; }

    public Par<V, K> intercambiar() {
        return new Par<>(segundo, primero);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Par<?, ?> par)) return false;
        return primero.equals(par.primero) && segundo.equals(par.segundo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(primero, segundo);
    }
}
