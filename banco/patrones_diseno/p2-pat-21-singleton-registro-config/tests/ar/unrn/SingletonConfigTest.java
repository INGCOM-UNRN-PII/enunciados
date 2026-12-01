package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class SingletonConfigTest {
    @BeforeEach
    void reset() {
        RegistroConfiguracion.instancia().limpiar();
    }

    @Test
    @DisplayName("Devuelve siempre exactamente la misma referencia")
    void mismaInstancia() {
        assertSame(RegistroConfiguracion.instancia(), RegistroConfiguracion.instancia());
    }

    @Test
    @DisplayName("Comparte estado entre llamadas a instancia()")
    void comparteEstado() {
        RegistroConfiguracion.instancia().definir("entorno", "produccion");
        assertEquals(Optional.of("produccion"), RegistroConfiguracion.instancia().obtener("entorno"));
    }

    @Test
    @DisplayName("limpiar() elimina todas las claves")
    void limpiarVacia() {
        RegistroConfiguracion.instancia().definir("a", "1");
        RegistroConfiguracion.instancia().limpiar();
        assertTrue(RegistroConfiguracion.instancia().obtener("a").isEmpty());
    }

    @Test
    @DisplayName("Rechaza clave en blanco o valor nulo")
    void validaEntradas() {
        var cfg = RegistroConfiguracion.instancia();
        assertThrows(IllegalArgumentException.class, () -> cfg.definir(" ", "v"));
        assertThrows(NullPointerException.class, () -> cfg.definir("k", null));
    }
}
