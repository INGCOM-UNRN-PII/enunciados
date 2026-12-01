package ar.unrn;

public interface TransformadorDatos<T, R> {
    R transformar(T entrada);
}
