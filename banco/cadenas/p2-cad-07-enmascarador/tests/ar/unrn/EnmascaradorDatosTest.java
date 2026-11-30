package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnmascaradorDatosTest {
    @Test
    @DisplayName("Enmascara tarjeta con espacios o guiones")
    void tarjetaValida() {
        assertEquals("****-****-****-5678", EnmascaradorDatos.enmascararTarjeta("4532 1234 9999 5678"));
        assertEquals("****-****-****-1234", EnmascaradorDatos.enmascararTarjeta("1234"));
    }

    @Test
    @DisplayName("Enmascara email preservando inicial y dominio")
    void emailValido() {
        assertEquals("j***@unrn.edu.ar", EnmascaradorDatos.enmascararEmail("juan.perez@unrn.edu.ar"));
        assertEquals("a***@x.com", EnmascaradorDatos.enmascararEmail("a@x.com"));
    }

    @Test
    @DisplayName("Rechaza tarjetas inválidas")
    void tarjetaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> EnmascaradorDatos.enmascararTarjeta("123"));
        assertThrows(IllegalArgumentException.class, () -> EnmascaradorDatos.enmascararTarjeta("1234abcd"));
    }

    @Test
    @DisplayName("Rechaza emails inválidos")
    void emailInvalido() {
        assertThrows(IllegalArgumentException.class, () -> EnmascaradorDatos.enmascararEmail("@unrn.edu.ar"));
        assertThrows(IllegalArgumentException.class, () -> EnmascaradorDatos.enmascararEmail("sinArroba.com"));
    }
}
