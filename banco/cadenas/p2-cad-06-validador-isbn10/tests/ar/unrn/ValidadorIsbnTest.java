package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorIsbnTest {
    @Test
    @DisplayName("Valida ISBN-10 con guiones y dígito final numérico")
    void isbnValidoNumerico() {
        assertTrue(ValidadorIsbn.esIsbn10Valido("0-306-40615-2"));
        assertTrue(ValidadorIsbn.esIsbn10Valido("0306406152"));
    }

    @Test
    @DisplayName("Valida ISBN-10 terminado en X")
    void isbnValidoConX() {
        assertTrue(ValidadorIsbn.esIsbn10Valido("0-8044-2957-X"));
        assertTrue(ValidadorIsbn.esIsbn10Valido("080442957x"));
    }

    @Test
    @DisplayName("Rechaza dígito de control incorrecto")
    void digitoIncorrecto() {
        assertFalse(ValidadorIsbn.esIsbn10Valido("0-306-40615-3"));
    }

    @Test
    @DisplayName("Rechaza longitud incorrecta, caracteres inválidos o null")
    void formatoInvalido() {
        assertFalse(ValidadorIsbn.esIsbn10Valido(null));
        assertFalse(ValidadorIsbn.esIsbn10Valido("12345"));
        assertFalse(ValidadorIsbn.esIsbn10Valido("X306406152"));
    }
}
