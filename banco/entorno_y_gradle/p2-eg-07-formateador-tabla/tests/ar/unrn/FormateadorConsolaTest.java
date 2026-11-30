package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FormateadorConsolaTest {
    @Test
    @DisplayName("Formatea fila con nota numérica")
    void filaConNota() {
        assertEquals("Ana                  |   9", FormateadorConsola.formatearFila("Ana", 9));
        assertEquals("Juan                 |  10", FormateadorConsola.formatearFila("Juan", 10));
    }

    @Test
    @DisplayName("Formatea fila con nota ausente y recorta nombres largos")
    void filaAusenteYNombreLargo() {
        assertEquals("12345678901234567890 | N/A",
            FormateadorConsola.formatearFila("12345678901234567890EXTRA", -1));
    }

    @Test
    @DisplayName("Genera separador de ancho indicado")
    void separador() {
        assertEquals("-----", FormateadorConsola.separador(5, '-'));
        assertEquals("", FormateadorConsola.separador(0, '='));
    }

    @Test
    @DisplayName("Lanza excepción ante datos inválidos")
    void datosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> FormateadorConsola.formatearFila(" ", 5));
        assertThrows(IllegalArgumentException.class, () -> FormateadorConsola.formatearFila("Ana", 11));
        assertThrows(IllegalArgumentException.class, () -> FormateadorConsola.separador(-1, '-'));
    }
}
