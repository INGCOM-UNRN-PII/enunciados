package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class CircuitBreakerTest {

    @Test
    @DisplayName("Abre el circuito al alcanzar el umbral y evita invocar la operación")
    void abreAlSuperarUmbral() {
        CircuitBreaker cb = new CircuitBreaker(2);
        AtomicInteger llamadas = new AtomicInteger();

        for (int i = 0; i < 2; i++) {
            assertThrows(IOException.class, () -> cb.ejecutar(() -> {
                llamadas.incrementAndGet();
                throw new IOException("timeout");
            }));
        }

        assertTrue(cb.estaAbierto());
        assertThrows(CircuitoAbiertoException.class, () -> cb.ejecutar(() -> {
            llamadas.incrementAndGet();
            return "ok";
        }));
        assertEquals(2, llamadas.get());
    }

    @Test
    @DisplayName("Un éxito reinicia el contador de fallos consecutivos")
    void exitoReseteaContador() throws Exception {
        CircuitBreaker cb = new CircuitBreaker(2);
        assertThrows(IOException.class, () -> cb.ejecutar(() -> {
            throw new IOException("fallo");
        }));
        assertEquals(1, cb.fallosConsecutivos());

        assertEquals("ok", cb.ejecutar(() -> "ok"));
        assertEquals(0, cb.fallosConsecutivos());
        assertFalse(cb.estaAbierto());
    }

    @Test
    @DisplayName("resetear cierra el circuito manualmente")
    void resetearManual() throws Exception {
        CircuitBreaker cb = new CircuitBreaker(1);
        assertThrows(RuntimeException.class, () -> cb.ejecutar(() -> {
            throw new RuntimeException("boom");
        }));
        assertTrue(cb.estaAbierto());

        cb.resetear();
        assertFalse(cb.estaAbierto());
        assertEquals("ok", cb.ejecutar(() -> "ok"));
    }

    @Test
    @DisplayName("Valida umbral y operación nula")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class, () -> new CircuitBreaker(0));
        CircuitBreaker cb = new CircuitBreaker(2);
        assertThrows(IllegalArgumentException.class, () -> cb.ejecutar(null));
    }
}
