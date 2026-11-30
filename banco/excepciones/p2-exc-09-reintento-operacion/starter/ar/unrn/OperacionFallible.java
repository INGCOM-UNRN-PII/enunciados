package ar.unrn;

@FunctionalInterface
public interface OperacionFallible<T> {
    T ejecutar() throws Exception;
}
