package ar.unrn;

public interface Validador<T> {
    boolean esValido(T valor);
    String mensajeError();
}
