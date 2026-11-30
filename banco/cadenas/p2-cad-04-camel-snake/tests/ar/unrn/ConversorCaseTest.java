package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConversorCaseTest {
    @Test
    @DisplayName("Convierte camelCase a snake_case")
    void camelASnake() {
        assertEquals("mi_nombre_var", ConversorCase.camelASnake("miNombreVar"));
        assertEquals("nombre", ConversorCase.camelASnake("Nombre"));
    }

    @Test
    @DisplayName("Convierte snake_case a camelCase")
    void snakeACamel() {
        assertEquals("miNombreVar", ConversorCase.snakeACamel("mi_nombre_var"));
        assertEquals("miNombre", ConversorCase.snakeACamel("__MI__NOMBRE__"));
    }

    @Test
    @DisplayName("Una sola palabra permanece en minúsculas")
    void unaPalabra() {
        assertEquals("total", ConversorCase.camelASnake("total"));
        assertEquals("total", ConversorCase.snakeACamel("TOTAL"));
    }

    @Test
    @DisplayName("Lanza excepción ante entradas nulas, vacías o solo guiones bajos")
    void entradasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> ConversorCase.camelASnake(null));
        assertThrows(IllegalArgumentException.class, () -> ConversorCase.snakeACamel("   "));
        assertThrows(IllegalArgumentException.class, () -> ConversorCase.snakeACamel("___"));
    }
}
