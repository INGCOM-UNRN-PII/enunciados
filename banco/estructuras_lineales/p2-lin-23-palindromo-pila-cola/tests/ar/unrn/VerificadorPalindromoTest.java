package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VerificadorPalindromoTest {

    @Test
    @DisplayName("Reconoce frases palíndromas ignorando espacios, signos y mayúsculas")
    void frasesPalindromas() {
        assertTrue(VerificadorPalindromo.esPalindromo("Anita lava la tina"));
        assertTrue(VerificadorPalindromo.esPalindromo("A man, a plan, a canal: Panama!"));
        assertTrue(VerificadorPalindromo.esPalindromo("12321"));
    }

    @Test
    @DisplayName("Rechaza textos que no son palíndromos")
    void noPalindromos() {
        assertFalse(VerificadorPalindromo.esPalindromo("Programacion 2"));
        assertFalse(VerificadorPalindromo.esPalindromo("ab"));
    }

    @Test
    @DisplayName("Cadena vacía o solo símbolos es palíndromo")
    void vaciaOSimbolos() {
        assertTrue(VerificadorPalindromo.esPalindromo(""));
        assertTrue(VerificadorPalindromo.esPalindromo("   ...   "));
    }

    @Test
    @DisplayName("Texto nulo lanza IllegalArgumentException")
    void textoNulo() {
        assertThrows(IllegalArgumentException.class, () -> VerificadorPalindromo.esPalindromo(null));
    }
}
