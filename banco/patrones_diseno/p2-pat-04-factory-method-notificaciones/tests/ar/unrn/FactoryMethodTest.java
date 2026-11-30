package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactoryMethodTest {
    @Test
    @DisplayName("CreadorEmail genera y envía por email")
    void email() {
        CreadorNotificacion c = new CreadorEmail();
        assertEquals("[EMAIL a a@b.com] Alerta", c.enviarAlerta("a@b.com", "Alerta"));
    }

    @Test
    @DisplayName("CreadorSms y CreadorPush usan sus respectivos canales")
    void smsYPush() {
        assertEquals("[SMS a 2920] Codigo", new CreadorSms().enviarAlerta("2920", "Codigo"));
        assertEquals("[PUSH a dev1] Hola", new CreadorPush().enviarAlerta("dev1", "Hola"));
    }

    @Test
    @DisplayName("Valida destino y mensaje no vacíos")
    void validaEntradas() {
        CreadorNotificacion c = new CreadorEmail();
        assertThrows(IllegalArgumentException.class, () -> c.enviarAlerta("  ", "Hola"));
        assertThrows(IllegalArgumentException.class, () -> c.enviarAlerta("a@b.com", ""));
    }

    @Test
    @DisplayName("Permite extender con un creador anónimo")
    void creadorExtensible() {
        CreadorNotificacion custom = new CreadorNotificacion() {
            protected Notificacion crearNotificacion() { return (d, m) -> "CUSTOM:" + d + ":" + m; }
        };
        assertEquals("CUSTOM:x:y", custom.enviarAlerta("x", "y"));
    }
}
