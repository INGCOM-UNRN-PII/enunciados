package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class EjecutorConReintentosTest {
    @Test
    @DisplayName("Retorna resultado cuando triunfa en el primer intento")
    void exitoInmediato() throws ReintentosAgotadosException {
        assertEquals("listo", EjecutorConReintentos.ejecutar(() -> "listo", 3));
    }

    @Test
    @DisplayName("Reintenta hasta tener éxito")
    void exitoTrasReintentos() throws ReintentosAgotadosException {
        AtomicInteger contador = new AtomicInteger(0);
        String res = EjecutorConReintentos.ejecutar(() -> {
            if (contador.incrementAndGet() < 3) {
                throw new IllegalStateException("Fallo temporal");
            }
            return "ok";
        }, 3);
        assertEquals("ok", res);
        assertEquals(3, contador.get());
    }

    @Test
    @DisplayName("Lanza ReintentosAgotadosException con la última causa")
    void agotaReintentos() {
        AtomicInteger contador = new AtomicInteger(0);
        ReintentosAgotadosException ex = assertThrows(ReintentosAgotadosException.class,
            () -> EjecutorConReintentos.ejecutar(() -> {
                int n = contador.incrementAndGet();
                throw new RuntimeException("Error #" + n);
            }, 2));
        assertEquals(2, ex.intentosRealizados());
        assertEquals("Error #2", ex.getCause().getMessage());
    }

    @Test
    @DisplayName("Valida parámetros nulos o no positivos")
    void parametrosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> EjecutorConReintentos.ejecutar(null, 2));
        assertThrows(IllegalArgumentException.class, () -> EjecutorConReintentos.ejecutar(() -> 1, 0));
    }
}
