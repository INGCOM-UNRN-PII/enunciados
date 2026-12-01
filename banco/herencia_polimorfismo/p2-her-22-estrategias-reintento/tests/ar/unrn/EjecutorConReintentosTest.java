package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class EjecutorConReintentosTest {
    @Test
    @DisplayName("Reintento fijo recupera tras fallos transitorios")
    void reintentoFijoExitoso() {
        EjecutorConReintentos ej = new EjecutorConReintentos(new ReintentoFijo(3, 100));
        AtomicInteger calls = new AtomicInteger(0);
        String res = ej.ejecutar(() -> {
            if (calls.incrementAndGet() < 3) {
                throw new IllegalStateException("Fallo transitorio");
            }
            return "OK";
        });
        assertEquals("OK", res);
        assertEquals(3, ej.intentosRealizados());
        assertEquals(200, ej.esperaTotalSimuladaMs());
    }

    @Test
    @DisplayName("Reintento exponencial respeta el tope máximo")
    void reintentoExponencialTope() {
        EstrategiaReintento est = new ReintentoExponencial(5, 100, 350);
        assertEquals(100, est.esperaMilisegundos(1));
        assertEquals(200, est.esperaMilisegundos(2));
        assertEquals(350, est.esperaMilisegundos(3));
        assertEquals(350, est.esperaMilisegundos(4));
    }

    @Test
    @DisplayName("Relanza excepción cuando se agotan los reintentos")
    void agotaReintentos() {
        EjecutorConReintentos ej = new EjecutorConReintentos(new ReintentoLineal(2, 50));
        assertThrows(IllegalStateException.class, () -> ej.ejecutar(() -> {
            throw new IllegalStateException("Error permanente");
        }));
        assertEquals(3, ej.intentosRealizados());
        assertEquals(150, ej.esperaTotalSimuladaMs()); // 50 + 100
    }

    @Test
    @DisplayName("Valida parámetros inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new EjecutorConReintentos(null));
        assertThrows(IllegalArgumentException.class, () -> new ReintentoExponencial(2, 200, 100));
        EjecutorConReintentos ej = new EjecutorConReintentos(new ReintentoFijo(1, 10));
        assertThrows(IllegalArgumentException.class, () -> ej.ejecutar(null));
    }
}
