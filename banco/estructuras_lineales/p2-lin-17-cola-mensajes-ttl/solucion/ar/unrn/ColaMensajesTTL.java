package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
import java.util.function.LongSupplier;

public class ColaMensajesTTL<T> {

    private static final class Entrada<T> {
        final T mensaje;
        final long timestamp;

        Entrada(T mensaje, long timestamp) {
            this.mensaje = mensaje;
            this.timestamp = timestamp;
        }
    }

    private final int capacidadMaxima;
    private final long ttlMillis;
    private final LongSupplier reloj;
    private final Deque<Entrada<T>> cola = new ArrayDeque<>();

    public ColaMensajesTTL(int capacidadMaxima, long ttlMillis, LongSupplier reloj) {
        if (capacidadMaxima <= 0 || ttlMillis <= 0 || reloj == null) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        this.capacidadMaxima = capacidadMaxima;
        this.ttlMillis = ttlMillis;
        this.reloj = reloj;
    }

    public void publicar(T mensaje) {
        if (mensaje == null) {
            throw new IllegalArgumentException("El mensaje no puede ser nulo");
        }
        purgarExpirados();
        if (cola.size() == capacidadMaxima) {
            cola.pollFirst();
        }
        cola.addLast(new Entrada<>(mensaje, reloj.getAsLong()));
    }

    public Optional<T> consumir() {
        purgarExpirados();
        Entrada<T> entrada = cola.pollFirst();
        return entrada == null ? Optional.empty() : Optional.of(entrada.mensaje);
    }

    public int vigentes() {
        purgarExpirados();
        return cola.size();
    }

    private void purgarExpirados() {
        long ahora = reloj.getAsLong();
        while (!cola.isEmpty() && ahora - cola.peekFirst().timestamp >= ttlMillis) {
            cola.pollFirst();
        }
    }
}
