package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraClasspathTest {
    @Test
    @DisplayName("Construye classpath deduplicado preservando orden")
    void construyeDeduplicado() {
        String cp = CalculadoraClasspath.construir(
            List.of("build/classes", " libs/a.jar ", "build/classes", "libs/b.jar"),
            ":"
        );
        assertEquals("build/classes:libs/a.jar:libs/b.jar", cp);
    }

    @Test
    @DisplayName("Divide classpath ignorando segmentos vacíos y duplicados")
    void divideClasspath() {
        assertEquals(
            List.of("a.jar", "b.jar"),
            CalculadoraClasspath.dividir("a.jar;;b.jar;a.jar;", ";")
        );
    }

    @Test
    @DisplayName("Maneja lista vacía y cadena vacía")
    void vacios() {
        assertEquals("", CalculadoraClasspath.construir(List.of(), ":"));
        assertTrue(CalculadoraClasspath.dividir("", ":").isEmpty());
    }

    @Test
    @DisplayName("Rechaza entradas inválidas o separadores vacíos")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraClasspath.construir(List.of(" "), ":"));
        assertThrows(IllegalArgumentException.class, () -> CalculadoraClasspath.construir(List.of("a.jar"), ""));
        assertThrows(IllegalArgumentException.class, () -> CalculadoraClasspath.dividir(null, ":"));
    }
}
