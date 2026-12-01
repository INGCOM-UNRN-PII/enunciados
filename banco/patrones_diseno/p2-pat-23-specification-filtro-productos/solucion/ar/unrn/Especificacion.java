package ar.unrn;

@FunctionalInterface
public interface Especificacion<T> {
    boolean cumple(T candidato);

    default Especificacion<T> and(Especificacion<T> otra) {
        return c -> this.cumple(c) && otra.cumple(c);
    }

    default Especificacion<T> or(Especificacion<T> otra) {
        return c -> this.cumple(c) || otra.cumple(c);
    }

    default Especificacion<T> not() {
        return c -> !this.cumple(c);
    }
}
