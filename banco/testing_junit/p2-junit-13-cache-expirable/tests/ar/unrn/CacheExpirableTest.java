package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CacheExpirableTest {

    private Instant ahora;
    private CacheExpirable<String, Integer> cache;

    @BeforeEach
    void setUp() {
        ahora = Instant.parse("2026-01-01T00:00:00Z");
        cache = new CacheExpirable<>(Duration.ofSeconds(60), () -> ahora);
    }

    @Test
    @DisplayName("Devuelve el valor antes de cumplirse el TTL")
    void devuelveAntesDeExpirar() {
        cache.guardar("k1", 42);
        ahora = ahora.plusSeconds(59);
        assertEquals(Optional.of(42), cache.obtener("k1"));
    }

    @Test
    @DisplayName("Expira exactamente al alcanzarse el TTL")
    void expiraEnLimiteExacto() {
        cache.guardar("k1", 42);
        ahora = ahora.plusSeconds(60);
        assertEquals(Optional.empty(), cache.obtener("k1"));
    }

    @Test
    @DisplayName("Sobrescribir una clave renueva su TTL")
    void sobrescribirRenuevaTtl() {
        cache.guardar("k1", 10);
        ahora = ahora.plusSeconds(50);
        cache.guardar("k1", 20);
        ahora = ahora.plusSeconds(50);
        assertEquals(Optional.of(20), cache.obtener("k1"));
    }

    @Test
    @DisplayName("Rechaza TTL cero o negativo")
    void rechazaTtlInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new CacheExpirable<>(Duration.ZERO, () -> ahora));
        assertThrows(IllegalArgumentException.class, () -> new CacheExpirable<>(Duration.ofSeconds(-5), () -> ahora));
    }
}
