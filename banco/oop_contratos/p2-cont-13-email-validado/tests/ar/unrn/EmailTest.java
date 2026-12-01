package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmailTest {
    @Test
    @DisplayName("Normaliza espacios extremos y mayúsculas")
    void normalizacion() {
        Email e = Email.de("  Juan.Perez@UNRN.Edu.Ar ");
        assertEquals("juan.perez@unrn.edu.ar", e.valor());
        assertEquals("juan.perez", e.usuario());
        assertEquals("unrn.edu.ar", e.dominio());
    }

    @Test
    @DisplayName("Igualdad insensible a mayúsculas y espacios externos")
    void igualdad() {
        assertEquals(Email.de("ana@unrn.edu.ar"), Email.de("ANA@UNRN.EDU.AR"));
        assertEquals(Email.de("ana@unrn.edu.ar").hashCode(), Email.de("ANA@UNRN.EDU.AR").hashCode());
    }

    @Test
    @DisplayName("Rechaza formatos sin arroba o con múltiples arrobas")
    void arrobaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> Email.de("sinArroba.com"));
        assertThrows(IllegalArgumentException.class, () -> Email.de("a@b@c.com"));
        assertThrows(IllegalArgumentException.class, () -> Email.de("@dominio.com"));
    }

    @Test
    @DisplayName("Rechaza dominios inválidos o espacios internos")
    void dominioYEspaciosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> Email.de("user@localhost"));
        assertThrows(IllegalArgumentException.class, () -> Email.de("user@.com"));
        assertThrows(IllegalArgumentException.class, () -> Email.de("user@dom."));
        assertThrows(IllegalArgumentException.class, () -> Email.de("us er@dom.com"));
    }
}
