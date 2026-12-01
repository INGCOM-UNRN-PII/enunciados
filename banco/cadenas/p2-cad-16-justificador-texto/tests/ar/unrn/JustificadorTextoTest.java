package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class JustificadorTextoTest {
    @Test
    @DisplayName("Justifica múltiples líneas distribuyendo espacios")
    void justificaNormal() {
        List<String> res = JustificadorTexto.justificar("Hola mundo en Java puro", 11);
        assertEquals(List.of(
            "Hola  mundo",
            "en     Java",
            "puro       "
        ), res);
    }

    @Test
    @DisplayName("Maneja texto vacío o solo espacios")
    void textoVacio() {
        assertTrue(JustificadorTexto.justificar("   ", 10).isEmpty());
    }

    @Test
    @DisplayName("Todas las líneas tienen exactamente el ancho indicado")
    void anchoExacto() {
        List<String> res = JustificadorTexto.justificar("uno dos tres cuatro cinco", 10);
        for (String l : res) {
            assertEquals(10, l.length());
        }
    }

    @Test
    @DisplayName("Rechaza palabra más larga que el ancho o parámetros inválidos")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> JustificadorTexto.justificar("supercalifragilistico", 5));
        assertThrows(IllegalArgumentException.class, () -> JustificadorTexto.justificar(null, 10));
        assertThrows(IllegalArgumentException.class, () -> JustificadorTexto.justificar("hola", 0));
    }
}
