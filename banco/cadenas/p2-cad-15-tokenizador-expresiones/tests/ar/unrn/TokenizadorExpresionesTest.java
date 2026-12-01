package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TokenizadorExpresionesTest {
    @Test
    @DisplayName("Tokeniza expresión con enteros, decimales y paréntesis")
    void expresionCompleta() {
        assertEquals(
            List.of("(", "12", "+", "3.5", ")", "*", "2"),
            TokenizadorExpresiones.tokenizar(" (12 + 3.5) * 2 ")
        );
    }

    @Test
    @DisplayName("Soporta expresión vacía o solo espacios")
    void vacia() {
        assertTrue(TokenizadorExpresiones.tokenizar("   ").isEmpty());
    }

    @Test
    @DisplayName("Rechaza números decimales mal formados")
    void decimalesInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> TokenizadorExpresiones.tokenizar("3. + 1"));
        assertThrows(IllegalArgumentException.class, () -> TokenizadorExpresiones.tokenizar("1.2.3"));
        assertThrows(IllegalArgumentException.class, () -> TokenizadorExpresiones.tokenizar(".5"));
    }

    @Test
    @DisplayName("Rechaza caracteres desconocidos o entrada nula")
    void caracteresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> TokenizadorExpresiones.tokenizar("2 ^ 3"));
        assertThrows(IllegalArgumentException.class, () -> TokenizadorExpresiones.tokenizar(null));
    }
}
