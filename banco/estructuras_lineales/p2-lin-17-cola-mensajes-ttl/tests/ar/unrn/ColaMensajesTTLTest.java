package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import static org.junit.jupiter.api.Assertions.*;

class ColaMensajesTTLTest {

    @Test
    @DisplayName("Consume mensajes vigentes en orden FIFO")
    void consumoFifo() {
        AtomicLong reloj = new AtomicLong(1000);
        ColaMensajesTTL<String> cola = new ColaMensajesTTL<>(3, 500, reloj::get);
        cola.publicar("M1");
        reloj.addAndGet(100);
        cola.publicar("M2");
        assertEquals(2, cola.vigentes());
        assertEquals(Optional.of("M1"), cola.consumir());
        assertEquals(Optional.of("M2"), cola.consumir());
        assertEquals(Optional.empty(), cola.consumir());
    }

    @Test
    @DisplayName("Descarta automáticamente mensajes expirados según TTL")
    void descartePorTtl() {
        AtomicLong reloj = new AtomicLong(0);
        ColaMensajesTTL<String> cola = new ColaMensajesTTL<>(5, 100, reloj::get);
        cola.publicar("Viejo");
        reloj.set(60);
        cola.publicar("Nuevo");
        reloj.set(100);
        assertEquals(1, cola.vigentes());
        assertEquals(Optional.of("Nuevo"), cola.consumir());
    }

    @Test
    @DisplayName("Al superar capacidad máxima desaloja el mensaje más antiguo")
    void desalojoPorCapacidad() {
        AtomicLong reloj = new AtomicLong(0);
        ColaMensajesTTL<Integer> cola = new ColaMensajesTTL<>(2, 1000, reloj::get);
        cola.publicar(1);
        cola.publicar(2);
        cola.publicar(3);
        assertEquals(2, cola.vigentes());
        assertEquals(Optional.of(2), cola.consumir());
        assertEquals(Optional.of(3), cola.consumir());
    }

    @Test
    @DisplayName("Valida parámetros de constructor y mensaje no nulo")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ColaMensajesTTL<>(0, 100, () -> 0));
        assertThrows(IllegalArgumentException.class, () -> new ColaMensajesTTL<>(2, 0, () -> 0));
        assertThrows(IllegalArgumentException.class, () -> new ColaMensajesTTL<>(2, 100, null));
        ColaMensajesTTL<String> cola = new ColaMensajesTTL<>(2, 100, () -> 0);
        assertThrows(IllegalArgumentException.class, () -> cola.publicar(null));
    }
}
