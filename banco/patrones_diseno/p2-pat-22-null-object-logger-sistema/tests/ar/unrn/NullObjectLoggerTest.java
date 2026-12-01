package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class NullObjectLoggerTest {
    @Test
    @DisplayName("Registra info y error en LoggerMemoria")
    void registraEnMemoria() {
        var logger = new LoggerMemoria();
        var proc = new ProcesadorTareas(logger);
        int ok = proc.ejecutarLote(Arrays.asList("t1", " ", "t2"));
        assertEquals(2, ok);
        assertEquals(List.of("INFO: OK:t1", "ERROR: INVALIDA", "INFO: OK:t2"), logger.registros());
    }

    @Test
    @DisplayName("Funciona sin NullPointerException cuando se pasa null")
    void soportaNullConNullObject() {
        var proc = new ProcesadorTareas(null);
        assertEquals(1, proc.ejecutarLote(Arrays.asList("t1", null)));
    }

    @Test
    @DisplayName("LoggerNulo no falla ante llamadas")
    void loggerNuloNoFalla() {
        var logger = new LoggerNulo();
        assertDoesNotThrow(() -> {
            logger.info("x");
            logger.error("y");
        });
    }

    @Test
    @DisplayName("Lote vacío devuelve 0")
    void loteVacio() {
        var logger = new LoggerMemoria();
        var proc = new ProcesadorTareas(logger);
        assertEquals(0, proc.ejecutarLote(List.of()));
        assertTrue(logger.registros().isEmpty());
    }
}
