package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicLong;

import static org.junit.jupiter.api.Assertions.*;

class LimitadorTasaTest {

    private AtomicLong tiempo;
    private LimitadorTasa limiter;

    @BeforeEach
    void setUp() {
        tiempo = new AtomicLong(1000L);
        limiter = new LimitadorTasa(tiempo::get, 2, 500L);
    }

    @Test
    @DisplayName("Permite hasta maxPeticiones dentro de la ventana y bloquea la siguiente")
    void bloqueaAlSuperarLimite() {
        assertTrue(limiter.permitir("ip-1"));
        tiempo.addAndGet(100);
        assertTrue(limiter.permitir("ip-1"));
        assertFalse(limiter.permitir("ip-1"));
    }

    @Test
    @DisplayName("Libera cupo cuando la petición más vieja sale de la ventana")
    void ventanaDeslizante() {
        assertTrue(limiter.permitir("ip-1")); // t=1000
        tiempo.set(1200);
        assertTrue(limiter.permitir("ip-1")); // t=1200
        assertFalse(limiter.permitir("ip-1"));

        tiempo.set(1500); // 1500 - 500 = 1000 -> la marca de t=1000 expira
        assertTrue(limiter.permitir("ip-1"));
    }

    @Test
    @DisplayName("Aísla los contadores por cliente")
    void clientesIndependientes() {
        assertTrue(limiter.permitir("c1"));
        assertTrue(limiter.permitir("c1"));
        assertFalse(limiter.permitir("c1"));
        assertTrue(limiter.permitir("c2"));
    }

    @Test
    @DisplayName("Valida precondiciones")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class, () -> new LimitadorTasa(null, 1, 100));
        assertThrows(IllegalArgumentException.class, () -> new LimitadorTasa(() -> 0, 0, 100));
        assertThrows(IllegalArgumentException.class, () -> limiter.permitir(" "));
    }
}
