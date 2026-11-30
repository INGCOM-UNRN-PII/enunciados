package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LectorFlagsTest {
    @Test
    @DisplayName("Detecta switches presentes y ausentes")
    void switches() {
        String[] args = {"--verbose", "-q"};
        assertTrue(LectorFlags.tieneSwitch(args, "--verbose"));
        assertFalse(LectorFlags.tieneSwitch(args, "--debug"));
        assertFalse(LectorFlags.tieneSwitch(null, "--verbose"));
    }

    @Test
    @DisplayName("Lee flag con formato =")
    void flagConIgual() {
        String[] args = {"--env=prod", "--port=8080"};
        assertEquals("prod", LectorFlags.buscarFlag(args, "--env"));
        assertEquals("8080", LectorFlags.buscarFlag(args, "--port"));
    }

    @Test
    @DisplayName("Lee flag con valor en el siguiente argumento")
    void flagSeparado() {
        String[] args = {"--env", "staging"};
        assertEquals("staging", LectorFlags.buscarFlag(args, "--env"));
        assertNull(LectorFlags.buscarFlag(new String[]{"--env"}, "--env"));
    }

    @Test
    @DisplayName("Rechaza nombres de flag o switch vacíos")
    void nombresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> LectorFlags.tieneSwitch(new String[]{}, ""));
        assertThrows(IllegalArgumentException.class, () -> LectorFlags.buscarFlag(new String[]{}, null));
    }
}
