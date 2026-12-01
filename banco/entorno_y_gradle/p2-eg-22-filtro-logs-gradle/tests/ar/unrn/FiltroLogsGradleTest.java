package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FiltroLogsGradleTest {
    @Test
    @DisplayName("Filtra líneas por nivel mínimo")
    void filtraPorNivel() {
        List<String> logs = List.of(
            "[DEBUG] Iniciando daemon",
            "[INFO] Compilando",
            "linea suelta",
            "[WARN] Método deprecado",
            "[ERROR] Falló compilación"
        );
        assertEquals(
            List.of("[WARN] Método deprecado", "[ERROR] Falló compilación"),
            FiltroLogsGradle.filtrar(logs, FiltroLogsGradle.Nivel.WARN)
        );
    }

    @Test
    @DisplayName("Extrae mensajes de error únicos preservando orden")
    void erroresUnicos() {
        List<String> logs = List.of(
            "[ERROR] Falta punto y coma",
            "[INFO] Reintentando",
            "[ERROR] Falta punto y coma",
            "[ERROR] Símbolo no encontrado"
        );
        assertEquals(
            List.of("Falta punto y coma", "Símbolo no encontrado"),
            FiltroLogsGradle.erroresUnicos(logs)
        );
    }

    @Test
    @DisplayName("Maneja lista vacía sin errores")
    void listaVacia() {
        assertTrue(FiltroLogsGradle.filtrar(List.of(), FiltroLogsGradle.Nivel.DEBUG).isEmpty());
        assertTrue(FiltroLogsGradle.erroresUnicos(List.of()).isEmpty());
    }

    @Test
    @DisplayName("Rechaza argumentos nulos")
    void argumentosNulos() {
        assertThrows(IllegalArgumentException.class, () -> FiltroLogsGradle.filtrar(null, FiltroLogsGradle.Nivel.INFO));
        assertThrows(IllegalArgumentException.class, () -> FiltroLogsGradle.filtrar(List.of(), null));
        assertThrows(IllegalArgumentException.class, () -> FiltroLogsGradle.erroresUnicos(null));
    }
}
