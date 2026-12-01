package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AnalizadorSubcomandosTest {
    @Test
    @DisplayName("Analiza subcomando con flags y objetivos")
    void comandoCompleto() {
        ComandoCli cmd = AnalizadorSubcomandos.analizar(
            new String[]{"build", "--verbose", "--profile=prod", "core", "api"}
        );
        assertEquals("build", cmd.subcomando());
        assertTrue(cmd.verbose());
        assertEquals("prod", cmd.perfil());
        assertEquals(List.of("core", "api"), cmd.objetivos());
    }

    @Test
    @DisplayName("Usa valores por defecto cuando no hay flags")
    void valoresPorDefecto() {
        ComandoCli cmd = AnalizadorSubcomandos.analizar(new String[]{"test", "-v"});
        assertEquals("test", cmd.subcomando());
        assertTrue(cmd.verbose());
        assertEquals("default", cmd.perfil());
        assertTrue(cmd.objetivos().isEmpty());
    }

    @Test
    @DisplayName("Rechaza subcomandos inválidos o nulos")
    void subcomandoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> AnalizadorSubcomandos.analizar(null));
        assertThrows(IllegalArgumentException.class, () -> AnalizadorSubcomandos.analizar(new String[]{}));
        assertThrows(IllegalArgumentException.class, () -> AnalizadorSubcomandos.analizar(new String[]{"deploy"}));
    }

    @Test
    @DisplayName("Rechaza flags desconocidos o perfil vacío")
    void flagsInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> AnalizadorSubcomandos.analizar(new String[]{"run", "--unknown"}));
        assertThrows(IllegalArgumentException.class, () -> AnalizadorSubcomandos.analizar(new String[]{"run", "--profile="}));
    }
}
