package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class LectorConfiguracionTest {
    @Test
    @DisplayName("Lee entero válido")
    void leeEnteroValido() throws ConfiguracionException {
        assertEquals(8080, LectorConfiguracion.leerEntero(Map.of("puerto", " 8080 "), "puerto"));
    }

    @Test
    @DisplayName("Encadena NumberFormatException cuando el valor no es numérico")
    void encadenaCausa() {
        ConfiguracionException ex = assertThrows(ConfiguracionException.class,
            () -> LectorConfiguracion.leerEntero(Map.of("puerto", "abc"), "puerto"));
        assertInstanceOf(NumberFormatException.class, ex.getCause());
    }

    @Test
    @DisplayName("Usa valor por defecto cuando la clave falta en leerEnteroO")
    void valorPorDefecto() throws ConfiguracionException {
        assertEquals(3000, LectorConfiguracion.leerEnteroO(Map.of(), "puerto", 3000));
    }

    @Test
    @DisplayName("Lanza ConfiguracionException si falta clave obligatoria")
    void faltaClave() {
        assertThrows(ConfiguracionException.class,
            () -> LectorConfiguracion.leerEntero(Map.of(), "puerto"));
    }
}
