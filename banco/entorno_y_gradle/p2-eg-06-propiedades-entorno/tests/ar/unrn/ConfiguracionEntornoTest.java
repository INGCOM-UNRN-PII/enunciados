package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConfiguracionEntornoTest {
    @Test
    @DisplayName("Usa puerto por defecto cuando la propiedad está ausente o vacía")
    void puertoPorDefecto() {
        assertEquals(8080, ConfiguracionEntorno.resolverPuerto(null, 8080));
        assertEquals(8080, ConfiguracionEntorno.resolverPuerto("   ", 8080));
    }

    @Test
    @DisplayName("Parsea puerto válido desde propiedad")
    void puertoValido() {
        assertEquals(9090, ConfiguracionEntorno.resolverPuerto(" 9090 ", 8080));
    }

    @Test
    @DisplayName("Rechaza puertos fuera de rango o no numéricos")
    void puertoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> ConfiguracionEntorno.resolverPuerto("70000", 8080));
        assertThrows(IllegalArgumentException.class, () -> ConfiguracionEntorno.resolverPuerto("abc", 8080));
        assertThrows(IllegalArgumentException.class, () -> ConfiguracionEntorno.resolverPuerto(null, 0));
    }

    @Test
    @DisplayName("Detecta modo producción sin distinguir mayúsculas")
    void modoProduccion() {
        assertTrue(ConfiguracionEntorno.esModoProduccion("PROD"));
        assertTrue(ConfiguracionEntorno.esModoProduccion(" produccion "));
        assertFalse(ConfiguracionEntorno.esModoProduccion("dev"));
        assertFalse(ConfiguracionEntorno.esModoProduccion(null));
    }
}
