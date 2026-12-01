package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class CatalogoProductosTest {
    @Test
    @DisplayName("CacheMemoria evita consultar dos veces al origen")
    void hitEnCacheMemoria() {
        AtomicInteger llamadas = new AtomicInteger();
        OrigenProductos origen = sku -> {
            llamadas.incrementAndGet();
            return sku.equals("SKU-1") ? Optional.of("Monitor") : Optional.empty();
        };
        var catalogo = new CatalogoProductos(origen, new CacheMemoria<>());
        assertEquals(Optional.of("Monitor"), catalogo.obtenerNombre("SKU-1"));
        assertEquals(Optional.of("Monitor"), catalogo.obtenerNombre("SKU-1"));
        assertEquals(1, llamadas.get());
    }

    @Test
    @DisplayName("Invalidar SKU fuerza nueva lectura del origen")
    void invalidarSku() {
        AtomicInteger llamadas = new AtomicInteger();
        OrigenProductos origen = sku -> {
            llamadas.incrementAndGet();
            return Optional.of("Teclado");
        };
        var catalogo = new CatalogoProductos(origen, new CacheMemoria<>());
        catalogo.obtenerNombre("SKU-2");
        catalogo.invalidarSku("SKU-2");
        catalogo.obtenerNombre("SKU-2");
        assertEquals(2, llamadas.get());
    }

    @Test
    @DisplayName("CacheDeshabilitada siempre consulta el origen")
    void cacheDeshabilitada() {
        AtomicInteger llamadas = new AtomicInteger();
        OrigenProductos origen = sku -> {
            llamadas.incrementAndGet();
            return Optional.of("Mouse");
        };
        var catalogo = new CatalogoProductos(origen, new CacheDeshabilitada<>());
        catalogo.obtenerNombre("SKU-3");
        catalogo.obtenerNombre("SKU-3");
        assertEquals(2, llamadas.get());
    }

    @Test
    @DisplayName("No guarda en caché si el SKU no existe")
    void noCacheaAusentes() {
        AtomicInteger llamadas = new AtomicInteger();
        OrigenProductos origen = sku -> {
            llamadas.incrementAndGet();
            return Optional.empty();
        };
        var catalogo = new CatalogoProductos(origen, new CacheMemoria<>());
        assertTrue(catalogo.obtenerNombre("NO-EXISTE").isEmpty());
        assertTrue(catalogo.obtenerNombre("NO-EXISTE").isEmpty());
        assertEquals(2, llamadas.get());
    }
}
