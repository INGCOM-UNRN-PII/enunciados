package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompresorRleTest {
    @Test
    @DisplayName("Comprime y descomprime cadenas con repeticiones")
    void comprimirYDescomprimir() {
        assertEquals("3a2b1c", CompresorRle.comprimir("aaabbc"));
        assertEquals("aaabbc", CompresorRle.descomprimir("3a2b1c"));
        assertEquals("aaaaaaaaaaaa", CompresorRle.descomprimir("12a"));
    }

    @Test
    @DisplayName("Cadena vacía retorna cadena vacía")
    void cadenaVacia() {
        assertEquals("", CompresorRle.comprimir(""));
        assertEquals("", CompresorRle.descomprimir(""));
    }

    @Test
    @DisplayName("Rechaza dígitos al comprimir")
    void digitosAlComprimir() {
        assertThrows(IllegalArgumentException.class, () -> CompresorRle.comprimir("a2b"));
    }

    @Test
    @DisplayName("Rechaza formato inválido al descomprimir")
    void formatoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> CompresorRle.descomprimir("abc"));
        assertThrows(IllegalArgumentException.class, () -> CompresorRle.descomprimir("3a2"));
        assertThrows(IllegalArgumentException.class, () -> CompresorRle.descomprimir("0a"));
    }
}
