package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class GestorPreferenciasTest {

    @Test
    @DisplayName("Guarda y recarga preferencias tipadas en UTF-8")
    void guardarYRecargar(@TempDir Path tempDir) {
        Path cfg = tempDir.resolve("prefs.properties");
        GestorPreferencias gp = new GestorPreferencias(cfg);
        gp.establecer("tema", "oscuro");
        gp.establecer("fuente.tamanio", "14");
        gp.establecer("autoguardado", "true");
        gp.guardar();

        GestorPreferencias otro = new GestorPreferencias(cfg);
        assertEquals("oscuro", otro.obtenerTexto("tema", "claro"));
        assertEquals(14, otro.obtenerEntero("fuente.tamanio", 12));
        assertTrue(otro.obtenerBooleano("autoguardado", false));
    }

    @Test
    @DisplayName("Devuelve valores por defecto cuando las claves no existen")
    void valoresPorDefecto(@TempDir Path tempDir) {
        GestorPreferencias gp = new GestorPreferencias(tempDir.resolve("inexistente.properties"));
        assertEquals("es", gp.obtenerTexto("idioma", "es"));
        assertEquals(8080, gp.obtenerEntero("puerto", 8080));
        assertFalse(gp.obtenerBooleano("debug", false));
    }

    @Test
    @DisplayName("Recargar descarta modificaciones no guardadas")
    void recargarDescartaCambios(@TempDir Path tempDir) {
        Path cfg = tempDir.resolve("app.properties");
        GestorPreferencias gp = new GestorPreferencias(cfg);
        gp.establecer("modo", "inicial");
        gp.guardar();

        gp.establecer("modo", "modificado");
        gp.recargar();
        assertEquals("inicial", gp.obtenerTexto("modo", "otro"));
    }

    @Test
    @DisplayName("Lanza IllegalStateException si un entero es inválido")
    void enteroInvalido(@TempDir Path tempDir) {
        GestorPreferencias gp = new GestorPreferencias(tempDir.resolve("p.properties"));
        gp.establecer("reintentos", "abc");
        assertThrows(IllegalStateException.class, () -> gp.obtenerEntero("reintentos", 3));
    }
}
