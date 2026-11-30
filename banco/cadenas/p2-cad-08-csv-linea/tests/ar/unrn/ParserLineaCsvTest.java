package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ParserLineaCsvTest {
    @Test
    @DisplayName("Divide campos simples separados por coma")
    void camposSimples() {
        assertEquals(List.of("a", "b", "c"), ParserLineaCsv.dividirCampos("a,b,c"));
        assertEquals(List.of("a", "", "c"), ParserLineaCsv.dividirCampos("a,,c"));
    }

    @Test
    @DisplayName("Soporta comas y comillas escapadas dentro de comillas")
    void camposEntrecomillados() {
        assertEquals(List.of("1", "Pérez, Juan", "Dice \"Hola\""),
            ParserLineaCsv.dividirCampos("1,\"Pérez, Juan\",\"Dice \"\"Hola\"\"\""));
    }

    @Test
    @DisplayName("Línea vacía retorna lista vacía")
    void lineaVacia() {
        assertEquals(List.of(), ParserLineaCsv.dividirCampos(""));
    }

    @Test
    @DisplayName("Lanza excepción si hay comillas sin cerrar o línea nula")
    void errores() {
        assertThrows(IllegalArgumentException.class, () -> ParserLineaCsv.dividirCampos(null));
        assertThrows(IllegalArgumentException.class, () -> ParserLineaCsv.dividirCampos("a,\"sin cerrar"));
    }
}
