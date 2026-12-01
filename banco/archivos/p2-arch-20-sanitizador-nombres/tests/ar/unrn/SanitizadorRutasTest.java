package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SanitizadorRutasTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Sanitiza caracteres especiales y colapsa guiones bajos")
    void sanitizaNombreValido() {
        SanitizadorRutas s = new SanitizadorRutas();
        assertEquals("reporte_final_2026.pdf", s.sanitizarNombre("reporte final: 2026.pdf"));
    }

    @Test
    @DisplayName("Rechaza nombres vacíos o peligrosos")
    void rechazaNombresPeligrosos() {
        SanitizadorRutas s = new SanitizadorRutas();
        assertThrows(IllegalArgumentException.class, () -> s.sanitizarNombre(".."));
        assertThrows(IllegalArgumentException.class, () -> s.sanitizarNombre(".oculto"));
        assertThrows(IllegalArgumentException.class, () -> s.sanitizarNombre("   "));
    }

    @Test
    @DisplayName("Resuelve rutas seguras dentro del directorio base")
    void resuelveDentroDeBase() {
        SanitizadorRutas s = new SanitizadorRutas();
        Path res = s.resolverSeguro(tempDir, "sub/archivo.txt");
        assertTrue(res.startsWith(tempDir.toAbsolutePath().normalize()));
    }

    @Test
    @DisplayName("Bloquea path traversal con SecurityException")
    void bloqueaPathTraversal() {
        SanitizadorRutas s = new SanitizadorRutas();
        assertThrows(SecurityException.class, () -> s.resolverSeguro(tempDir, "../../etc/passwd"));
    }
}
