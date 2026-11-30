package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParserNotasTest {

    private final ParserNotas parser = new ParserNotas();

    @Test
    @DisplayName("Parsea múltiples actas ignorando líneas en blanco")
    void parseaMultiplesActas() {
        List<String> entrada = List.of(
            "1001;Ana Gómez;8;9;7",
            "   ",
            "1002;Luis Pérez;10;10;3.5"
        );
        List<ActaAlumno> esperado = List.of(
            new ActaAlumno("1001", "Ana Gómez", 8.0, true),
            new ActaAlumno("1002", "Luis Pérez", 7.83, false)
        );
        assertIterableEquals(esperado, parser.parsear(entrada));
    }

    @Test
    @DisplayName("Aprueba justo en el borde de promedio 6.0 con todas >= 4.0")
    void bordeAprobacion() {
        List<ActaAlumno> actas = parser.parsear(List.of("1003;Sol;4;6;8"));
        assertTrue(actas.get(0).aprobado());
        assertEquals(6.0, actas.get(0).promedio(), 0.001);
    }

    @Test
    @DisplayName("Falla ante columnas faltantes o notas fuera de rango")
    void fallaConLineasMalformadas() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> parser.parsear(List.of("1001;Ana;8;9"))),
            () -> assertThrows(IllegalArgumentException.class, () -> parser.parsear(List.of("1001;Ana;11;9;8"))),
            () -> assertThrows(IllegalArgumentException.class, () -> parser.parsear(List.of("1001;Ana;abc;9;8")))
        );
    }

    @Test
    @DisplayName("Lista vacía devuelve lista vacía")
    void listaVacia() {
        assertTrue(parser.parsear(List.of()).isEmpty());
    }
}
