package ar.unrn;

import java.util.Optional;
import java.util.function.LongSupplier;

public class ColaMensajesTTL<T> {

    public ColaMensajesTTL(int capacidadMaxima, long ttlMillis, LongSupplier reloj) {
        throw new UnsupportedOperationException("Completar");
    }

    public void publicar(T mensaje) {
        throw new UnsupportedOperationException("Completar");
    }

    public Optional<T> consumir() {
        throw new UnsupportedOperationException("Completar");
    }

    public int vigentes() {
        throw new UnsupportedOperationException("Completar");
    }
}
