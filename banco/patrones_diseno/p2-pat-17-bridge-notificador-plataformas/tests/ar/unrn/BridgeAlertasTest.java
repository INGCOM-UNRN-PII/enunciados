package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BridgeAlertasTest {
    @Test
    @DisplayName("Combina AlertaInformativa con CanalEmail")
    void infoPorEmail() {
        AlertaSistema alerta = new AlertaInformativa(new CanalEmail());
        assertEquals("[EMAIL] INFO: Backup ok", alerta.enviar("Backup ok"));
    }

    @Test
    @DisplayName("Combina AlertaUrgente con CanalPush en mayúsculas")
    void urgentePorPush() {
        AlertaSistema alerta = new AlertaUrgente(new CanalPush());
        assertEquals("[PUSH] URGENTE - DISCO LLENO", alerta.enviar("Disco lleno"));
    }

    @Test
    @DisplayName("Rechaza canal nulo")
    void canalNulo() {
        assertThrows(NullPointerException.class, () -> new AlertaUrgente(null));
    }

    @Test
    @DisplayName("Rechaza mensaje en blanco")
    void mensajeBlanco() {
        AlertaSistema alerta = new AlertaInformativa(new CanalPush());
        assertThrows(IllegalArgumentException.class, () -> alerta.enviar("  "));
    }
}
