package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CoordinadorTransaccionTest {

    private static class PasoStub implements PasoTransaccional {
        private final String id;
        private final boolean fallaEjecutar;
        private final boolean fallaDeshacer;
        private final List<String> bitacora;

        PasoStub(String id, boolean fallaEjecutar, boolean fallaDeshacer, List<String> bitacora) {
            this.id = id;
            this.fallaEjecutar = fallaEjecutar;
            this.fallaDeshacer = fallaDeshacer;
            this.bitacora = bitacora;
        }

        @Override
        public void ejecutar() throws TransaccionException {
            if (fallaEjecutar) {
                throw new TransaccionException("Fallo ejecutar " + id);
            }
            bitacora.add("exec:" + id);
        }

        @Override
        public void deshacer() throws TransaccionException {
            bitacora.add("undo:" + id);
            if (fallaDeshacer) {
                throw new TransaccionException("Fallo deshacer " + id);
            }
        }
    }

    @Test
    @DisplayName("Ejecuta todos los pasos sin deshacer cuando no hay errores")
    void ejecucionExitosa() throws TransaccionException {
        List<String> log = new ArrayList<>();
        CoordinadorTransaccion coord = new CoordinadorTransaccion();

        coord.ejecutarTodo(List.of(
                new PasoStub("1", false, false, log),
                new PasoStub("2", false, false, log),
                new PasoStub("3", false, false, log)
        ));

        assertEquals(List.of("exec:1", "exec:2", "exec:3"), log);
    }

    @Test
    @DisplayName("Si falla el paso 3, deshace paso 2 y paso 1 en orden inverso")
    void rollbackEnOrdenInverso() {
        List<String> log = new ArrayList<>();
        CoordinadorTransaccion coord = new CoordinadorTransaccion();

        TransaccionException ex = assertThrows(TransaccionException.class, () ->
                coord.ejecutarTodo(List.of(
                        new PasoStub("1", false, false, log),
                        new PasoStub("2", false, false, log),
                        new PasoStub("3", true, false, log)
                ))
        );

        assertEquals("Fallo ejecutar 3", ex.getMessage());
        assertEquals(0, ex.getSuppressed().length);
        assertEquals(List.of("exec:1", "exec:2", "undo:2", "undo:1"), log);
    }

    @Test
    @DisplayName("Si falla un rollback, lo adjunta como suprimida y continúa deshaciendo")
    void rollbackConFalloContinuaYAdjuntaSuprimida() {
        List<String> log = new ArrayList<>();
        CoordinadorTransaccion coord = new CoordinadorTransaccion();

        TransaccionException ex = assertThrows(TransaccionException.class, () ->
                coord.ejecutarTodo(List.of(
                        new PasoStub("1", false, false, log),
                        new PasoStub("2", false, true, log),
                        new PasoStub("3", true, false, log)
                ))
        );

        assertEquals("Fallo ejecutar 3", ex.getMessage());
        assertEquals(1, ex.getSuppressed().length);
        assertEquals("Fallo deshacer 2", ex.getSuppressed()[0].getMessage());
        assertEquals(List.of("exec:1", "exec:2", "undo:2", "undo:1"), log);
    }

    @Test
    @DisplayName("Rechaza lista nula o con pasos nulos")
    void entradasInvalidas() {
        CoordinadorTransaccion coord = new CoordinadorTransaccion();
        assertThrows(IllegalArgumentException.class, () -> coord.ejecutarTodo(null));
        assertThrows(IllegalArgumentException.class, () -> coord.ejecutarTodo(Arrays.asList((PasoTransaccional) null)));
    }
}
