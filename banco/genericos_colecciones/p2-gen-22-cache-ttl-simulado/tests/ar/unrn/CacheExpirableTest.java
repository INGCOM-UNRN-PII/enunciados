package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.concurrent.atomic.AtomicLong;
import static org.junit.jupiter.api.Assertions.*;

class CacheExpirableTest {
    @Test
    @DisplayName("Retorna valor antes de expirar y vacío al alcanzar TTL")
    void expiracionDeterministica() {
        AtomicLong reloj = new AtomicLong(1000);
        CacheExpirable<String, String> cache = new CacheExpirable<>(reloj::get);
        cache.put("token", "abc", 500);

        reloj.set(1499);
        assertEquals("abc", cache.get("token").orElseThrow());

        reloj.set(1500);
        assertTrue(cache.get("token").isEmpty());
        assertEquals(0, cache.size());
    }

    @Test
    @DisplayName("limpiarExpirados elimina solo vencidos y reporta cantidad")
    void limpiarExpirados() {
        AtomicLong reloj = new AtomicLong(0);
        CacheExpirable<String, Integer> cache = new CacheExpirable<>(reloj::get);
        cache.put("corto", 1, 100);
        cache.put("largo", 2, 500);

        reloj.set(200);
        assertEquals(1, cache.limpiarExpirados());
        assertEquals(1, cache.size());
        assertEquals(2, cache.get("largo").orElseThrow());
    }

    @Test
    @DisplayName("Sobreescribir clave renueva su TTL")
    void renovarTtl() {
        AtomicLong reloj = new AtomicLong(0);
        CacheExpirable<String, String> cache = new CacheExpirable<>(reloj::get);
        cache.put("k", "v1", 100);
        reloj.set(80);
        cache.put("k", "v2", 100);
        reloj.set(150);
        assertEquals("v2", cache.get("k").orElseThrow());
    }

    @Test
    @DisplayName("Valida argumentos nulos y TTL inválido")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new CacheExpirable<>(null));
        CacheExpirable<String, String> cache = new CacheExpirable<>(() -> 0L);
        assertThrows(IllegalArgumentException.class, () -> cache.put(null, "a", 10));
        assertThrows(IllegalArgumentException.class, () -> cache.put("a", "b", 0));
        assertThrows(IllegalArgumentException.class, () -> cache.get(null));
    }
}
