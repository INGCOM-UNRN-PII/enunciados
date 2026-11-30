package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorPaqueteTest {
    @Test
    @DisplayName("Acepta paquetes válidos y genera ruta relativa")
    void paqueteValido() {
        assertTrue(ValidadorPaquete.esPaqueteValido("ar.unrn.tp1"));
        assertEquals("ar/unrn/tp1", ValidadorPaquete.rutaRelativa("ar.unrn.tp1"));
    }

    @Test
    @DisplayName("Rechaza puntos consecutivos o extremos")
    void puntosInvalidos() {
        assertFalse(ValidadorPaquete.esPaqueteValido(".ar.unrn"));
        assertFalse(ValidadorPaquete.esPaqueteValido("ar.unrn."));
        assertFalse(ValidadorPaquete.esPaqueteValido("ar..unrn"));
    }

    @Test
    @DisplayName("Rechaza mayúsculas o dígitos iniciales y palabras reservadas")
    void caracteresYReservadas() {
        assertFalse(ValidadorPaquete.esPaqueteValido("ar.Unrn"));
        assertFalse(ValidadorPaquete.esPaqueteValido("ar.1tp"));
        assertFalse(ValidadorPaquete.esPaqueteValido("ar.class.tp"));
    }

    @Test
    @DisplayName("rutaRelativa lanza excepción si el paquete es inválido")
    void rutaRelativaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> ValidadorPaquete.rutaRelativa("ar.public"));
    }
}
