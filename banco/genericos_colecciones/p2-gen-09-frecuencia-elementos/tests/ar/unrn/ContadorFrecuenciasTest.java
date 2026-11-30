package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ContadorFrecuenciasTest {

    @Test
    @DisplayName("Cuenta frecuencias y encuentra el elemento más frecuente")
    void cuentaYMasFrecuente() {
        ContadorFrecuencias<String> c = new ContadorFrecuencias<>();
        c.registrarTodos(List.of("java", "oop", "java", "junit", "java"));
        assertEquals(3, c.frecuenciaDe("java"));
        assertEquals(1, c.frecuenciaDe("oop"));
        assertEquals(0, c.frecuenciaDe("python"));
        assertEquals(Optional.of("java"), c.masFrecuente());
    }

    @Test
    @DisplayName("masFrecuente devuelve Optional.empty() si no hay registros")
    void vacio() {
        ContadorFrecuencias<Integer> c = new ContadorFrecuencias<>();
        assertTrue(c.masFrecuente().isEmpty());
    }

    @Test
    @DisplayName("registrarTodos acepta subtipos mediante wildcard ? extends T")
    void aceptaSubtipos() {
        ContadorFrecuencias<Number> c = new ContadorFrecuencias<>();
        c.registrarTodos(List.of(1, 2, 1));
        assertEquals(2, c.frecuenciaDe(1));
    }

    @Test
    @DisplayName("Rechaza registrar elementos nulos")
    void rechazaNull() {
        ContadorFrecuencias<String> c = new ContadorFrecuencias<>();
        assertThrows(NullPointerException.class, () -> c.registrar(null));
    }
}
