package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EjecutorSeguroTest {
    @Test
    @DisplayName("Ejecuta comando y cierra la sesión")
    void ejecucionNormal() {
        SesionRecurso sesion = new SesionRecurso();
        assertEquals("OK:PING", EjecutorSeguro.ejecutarYCerrar(sesion, "PING"));
        assertTrue(sesion.estaCerrada());
    }

    @Test
    @DisplayName("Cierra la sesión incluso cuando ejecutar lanza excepción")
    void cierraAnteError() {
        SesionRecurso sesion = new SesionRecurso();
        assertThrows(RuntimeException.class, () -> EjecutorSeguro.ejecutarYCerrar(sesion, "FALLAR"));
        assertTrue(sesion.estaCerrada());
    }

    @Test
    @DisplayName("Lanza IllegalStateException si se usa una sesión cerrada")
    void usarCerrada() {
        SesionRecurso sesion = new SesionRecurso();
        sesion.close();
        assertThrows(IllegalStateException.class, () -> sesion.ejecutar("PING"));
    }

    @Test
    @DisplayName("Rechaza sesión nula")
    void sesionNula() {
        assertThrows(IllegalArgumentException.class, () -> EjecutorSeguro.ejecutarYCerrar(null, "PING"));
    }
}
