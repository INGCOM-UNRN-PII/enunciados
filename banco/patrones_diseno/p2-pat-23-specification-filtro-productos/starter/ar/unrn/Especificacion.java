package ar.unrn;

@FunctionalInterface
public interface Especificacion<T> {
    boolean cumple(T candidato);

    default Especificacion<T> and(Especificacion<T> otra) { throw new UnsupportedOperationException("Completar"); }
    default Especificacion<T> or(Especificacion<T> otra) { throw new UnsupportedOperationException("Completar"); }
    default Especificacion<T> not() { throw new UnsupportedOperationException("Completar"); }
}
