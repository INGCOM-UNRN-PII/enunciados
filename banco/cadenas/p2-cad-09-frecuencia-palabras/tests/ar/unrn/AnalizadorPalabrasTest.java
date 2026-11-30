package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnalizadorPalabrasTest {
    @Test
    @DisplayName("Cuenta palabras únicas ignorando puntuación y mayúsculas")
    void palabrasUnicas() {
        assertEquals(3, AnalizadorPalabras.contarPalabrasUnicas("Hola, hola! Mundo Java."));
        assertEquals(0, AnalizadorPalabras.contarPalabrasUnicas("..."));
    }

    @Test
    @DisplayName("Encuentra la palabra más frecuente")
    void masFrecuente() {
        assertEquals("java", AnalizadorPalabras.palabraMasFrecuente("Java es genial. Me gusta java!"));
    }

    @Test
    @DisplayName("Desempata por orden lexicográfico")
    void desempate() {
        assertEquals("arbol", AnalizadorPalabras.palabraMasFrecuente("casa arbol"));
    }

    @Test
    @DisplayName("Lanza excepción si no hay palabras")
    void sinPalabras() {
        assertThrows(IllegalArgumentException.class, () -> AnalizadorPalabras.palabraMasFrecuente(null));
        assertThrows(IllegalArgumentException.class, () -> AnalizadorPalabras.palabraMasFrecuente("   ---  "));
    }
}
