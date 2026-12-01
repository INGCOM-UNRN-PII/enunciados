package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EjecutorConFallbackTest {

    @Test
    @DisplayName("Usa el segundo proveedor cuando falla el primero")
    void fallbackExitoso() throws EjecucionFallidaException {
        EjecutorConFallback ejecutor = new EjecutorConFallback(List.of(
                s -> { throw new EjecucionFallidaException("primario caído"); },
                s -> "respuesta:" + s
        ));

        assertEquals("respuesta:ping", ejecutor.ejecutar("ping"));
    }

    @Test
    @DisplayName("Si todos fallan, lanza la última excepción con las previas suprimidas")
    void todosFallanConservaSuprimidas() {
        EjecutorConFallback ejecutor = new EjecutorConFallback(List.of(
                s -> { throw new EjecucionFallidaException("error 1"); },
                s -> { throw new EjecucionFallidaException("error 2"); },
                s -> { throw new EjecucionFallidaException("error 3"); }
        ));

        EjecucionFallidaException ex = assertThrows(EjecucionFallidaException.class, () -> ejecutor.ejecutar("req"));
        assertEquals("error 3", ex.getMessage());
        assertEquals(2, ex.getSuppressed().length);
        assertEquals("error 1", ex.getSuppressed()[0].getMessage());
        assertEquals("error 2", ex.getSuppressed()[1].getMessage());
    }

    @Test
    @DisplayName("No invoca secundarios si el primario tiene éxito")
    void cortoCircuitoAlExito() throws EjecucionFallidaException {
        EjecutorConFallback ejecutor = new EjecutorConFallback(List.of(
                s -> "ok-primario",
                s -> { throw new AssertionError("No debería invocarse"); }
        ));
        assertEquals("ok-primario", ejecutor.ejecutar("x"));
    }

    @Test
    @DisplayName("Valida lista vacía/nula y solicitud nula")
    void precondiciones() {
        assertThrows(IllegalArgumentException.class, () -> new EjecutorConFallback(List.of()));
        assertThrows(IllegalArgumentException.class, () -> new EjecutorConFallback(null));
        EjecutorConFallback ejecutor = new EjecutorConFallback(List.of(s -> s));
        assertThrows(IllegalArgumentException.class, () -> ejecutor.ejecutar(null));
    }
}
