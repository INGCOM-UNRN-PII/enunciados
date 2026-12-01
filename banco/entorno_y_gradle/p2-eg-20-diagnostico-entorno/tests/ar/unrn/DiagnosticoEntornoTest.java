package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class DiagnosticoEntornoTest {
    @Test
    @DisplayName("Entorno completo y saludable no genera advertencias")
    void entornoSano() {
        Map<String, String> env = Map.of(
            "JAVA_HOME", "/usr/lib/jvm/java-21",
            "GRADLE_USER_HOME", "/home/user/.gradle",
            "JAVA_OPTS", "-Xms256m -Xmx2g"
        );
        assertTrue(DiagnosticoEntorno.diagnosticar(env).isEmpty());
        assertEquals(2048, DiagnosticoEntorno.extraerXmxEnMb("-Xms256m -Xmx2g"));
    }

    @Test
    @DisplayName("Detecta variables faltantes y Xmx bajo")
    void entornoConAdvertencias() {
        Map<String, String> env = Map.of("JAVA_OPTS", "-Xmx256m");
        assertEquals(
            List.of("FALTA_JAVA_HOME", "FALTA_GRADLE_USER_HOME", "XMX_BAJO"),
            DiagnosticoEntorno.diagnosticar(env)
        );
    }

    @Test
    @DisplayName("Detecta Xmx inválido y retorna -1 si no está presente")
    void xmxCasosEspeciales() {
        assertEquals(-1, DiagnosticoEntorno.extraerXmxEnMb("-Dapp.env=dev"));
        assertThrows(IllegalArgumentException.class, () -> DiagnosticoEntorno.extraerXmxEnMb("-Xmxabc"));
        assertEquals(List.of("XMX_INVALIDO"), DiagnosticoEntorno.diagnosticar(Map.of(
            "JAVA_HOME", "/jvm",
            "GRADLE_USER_HOME", "/gradle",
            "JAVA_OPTS", "-Xmx0m"
        )));
    }

    @Test
    @DisplayName("Rechaza mapa nulo")
    void mapaNulo() {
        assertThrows(IllegalArgumentException.class, () -> DiagnosticoEntorno.diagnosticar(null));
    }
}
