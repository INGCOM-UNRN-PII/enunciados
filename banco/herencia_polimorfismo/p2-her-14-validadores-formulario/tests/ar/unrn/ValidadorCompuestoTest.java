package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorCompuestoTest {
    @Test
    @DisplayName("Validador compuesto acumula todos los errores en orden")
    void acumulaErrores() {
        ValidadorCompuesto<String> v = new ValidadorCompuesto<>(List.of(
                new NoVacio(),
                new LongitudMinima(5)
        ));
        List<String> errores = v.validar("  ");
        assertEquals(2, errores.size());
        assertFalse(v.esValido("  "));
        assertTrue(v.esValido("abcde"));
    }

    @Test
    @DisplayName("Rango numérico valida extremos y nulos")
    void rangoNumerico() {
        RangoNumerico r = new RangoNumerico(18, 65);
        assertTrue(r.esValido(18));
        assertTrue(r.esValido(65));
        assertFalse(r.esValido(17));
        assertFalse(r.esValido(null));
    }

    @Test
    @DisplayName("Longitud mínima válida con texto exacto")
    void longitudMinima() {
        LongitudMinima lm = new LongitudMinima(3);
        assertTrue(lm.esValido("abc"));
        assertFalse(lm.esValido("ab"));
        assertFalse(lm.esValido(null));
    }

    @Test
    @DisplayName("Rechaza parámetros inválidos en constructores")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new LongitudMinima(0));
        assertThrows(IllegalArgumentException.class, () -> new RangoNumerico(10, 5));
        assertThrows(IllegalArgumentException.class, () -> new ValidadorCompuesto<>(null));
    }
}
