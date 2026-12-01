package ar.unrn;

@FunctionalInterface
public interface OperacionRemota<T> {
    T ejecutar() throws Exception;
}
