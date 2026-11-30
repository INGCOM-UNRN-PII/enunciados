package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VerificadorJdkTest {
    @Test
    @DisplayName("Extrae versión mayor en formato moderno")
    void formatoModerno() {
        assertEquals(24, VerificadorJdk.extraerVersionMayor("24.0.1"));
        assertEquals(17, VerificadorJdk.extraerVersionMayor("17"));
        assertEquals(21, VerificadorJdk.extraerVersionMayor("21-ea"));
    }

    @Test
    @DisplayName("Extrae versión mayor en formato legado 1.x")
    void formatoLegado() {
        assertEquals(8, VerificadorJdk.extraerVersionMayor("1.8.0_402"));
    }

    @Test
    @DisplayName("Verifica cumplimiento de versión mínima")
    void cumpleMinimo() {
        assertTrue(VerificadorJdk.cumpleMinimo("24.0.1", 21));
        assertFalse(VerificadorJdk.cumpleMinimo("17.0.9", 21));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException ante entrada inválida")
    void entradaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> VerificadorJdk.extraerVersionMayor(""));
        assertThrows(IllegalArgumentException.class, () -> VerificadorJdk.extraerVersionMayor("abc"));
        assertThrows(IllegalArgumentException.class, () -> VerificadorJdk.cumpleMinimo("21", 0));
    }
}
