package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RegistroEventosTest {

    @Test
    @DisplayName("Registra eventos en modo append-only y permite leerlos")
    void registrarYLeer(@TempDir Path tempDir) {
        Path log = tempDir.resolve("eventos.log");
        RegistroEventos reg = new RegistroEventos(log);
        reg.registrar("INFO", "Inicio del sistema");
        reg.registrar("WARN", "Memoria alta");
        reg.registrar("INFO", "Usuario conectado");

        assertEquals(3, reg.cantidadEventos());
        List<EventoLog> infos = reg.filtrarPorTipo("INFO");
        assertEquals(2, infos.size());
        assertEquals("Inicio del sistema", infos.get(0).mensaje());
    }

    @Test
    @DisplayName("Mantiene eventos previos al crear una nueva instancia sobre el mismo archivo")
    void persistenciaEntreInstancias(@TempDir Path tempDir) {
        Path log = tempDir.resolve("app.log");
        new RegistroEventos(log).registrar("ERROR", "Falla de red");
        RegistroEventos segundo = new RegistroEventos(log);
        segundo.registrar("INFO", "Reconexión exitosa");

        assertEquals(2, segundo.cantidadEventos());
    }

    @Test
    @DisplayName("Archivo inexistente retorna 0 eventos")
    void archivoInexistente(@TempDir Path tempDir) {
        RegistroEventos reg = new RegistroEventos(tempDir.resolve("inexistente.log"));
        assertEquals(0, reg.cantidadEventos());
        assertTrue(reg.leerTodos().isEmpty());
    }

    @Test
    @DisplayName("Rechaza tipo o mensaje con delimitador '|' o en blanco")
    void validaEntradas(@TempDir Path tempDir) {
        RegistroEventos reg = new RegistroEventos(tempDir.resolve("v.log"));
        assertThrows(IllegalArgumentException.class, () -> reg.registrar("IN|FO", "ok"));
        assertThrows(IllegalArgumentException.class, () -> reg.registrar("INFO", ""));
        assertThrows(IllegalArgumentException.class, () -> reg.registrar("INFO", "a|b"));
    }
}
