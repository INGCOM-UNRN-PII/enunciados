package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificacionTest {

    @Test
    @DisplayName("NotificacionEmail ejecuta el método plantilla completo")
    void email() {
        Notificacion n = new NotificacionEmail();
        assertEquals("[SMTP] EMAIL a ana@unrn.edu.ar: Hola", n.enviar("ana@unrn.edu.ar", "Hola"));
    }

    @Test
    @DisplayName("NotificacionSms acepta hasta 160 caracteres")
    void smsValido() {
        Notificacion n = new NotificacionSms();
        String msg = "a".repeat(160);
        assertEquals("[GSM] SMS a 2920112233: " + msg, n.enviar("2920112233", msg));
    }

    @Test
    @DisplayName("NotificacionSms rechaza mensajes mayores a 160 caracteres")
    void smsLargo() {
        Notificacion n = new NotificacionSms();
        assertThrows(IllegalArgumentException.class, () -> n.enviar("2920112233", "a".repeat(161)));
    }

    @Test
    @DisplayName("La plantilla rechaza destinatario o mensaje vacío")
    void validaCamposPlantilla() {
        Notificacion n = new NotificacionEmail();
        assertThrows(IllegalArgumentException.class, () -> n.enviar("", "Hola"));
        assertThrows(IllegalArgumentException.class, () -> n.enviar("ana@unrn.edu.ar", " "));
    }
}
