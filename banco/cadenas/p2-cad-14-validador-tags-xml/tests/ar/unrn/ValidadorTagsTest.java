package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorTagsTest {
    @Test
    @DisplayName("Acepta XML bien anidado y autocerrado")
    void xmlValido() {
        assertTrue(ValidadorTags.sonTagsBalanceados("<root><item>Hola</item><br/></root>"));
        assertTrue(ValidadorTags.sonTagsBalanceados("texto plano sin tags"));
    }

    @Test
    @DisplayName("Rechaza etiquetas mal cerradas o desbalanceadas")
    void xmlMalBalanceado() {
        assertFalse(ValidadorTags.sonTagsBalanceados("<a><b></a></b>"));
        assertFalse(ValidadorTags.sonTagsBalanceados("<a><b></b>"));
        assertFalse(ValidadorTags.sonTagsBalanceados("</a>"));
    }

    @Test
    @DisplayName("Rechaza delimitadores sueltos o nombres vacíos")
    void sintaxisInvalida() {
        assertFalse(ValidadorTags.sonTagsBalanceados("<>hola</>"));
        assertFalse(ValidadorTags.sonTagsBalanceados("<tag sin cerrar"));
        assertFalse(ValidadorTags.sonTagsBalanceados("a > b"));
    }

    @Test
    @DisplayName("Rechaza entrada nula")
    void nulo() {
        assertThrows(IllegalArgumentException.class, () -> ValidadorTags.sonTagsBalanceados(null));
    }
}
