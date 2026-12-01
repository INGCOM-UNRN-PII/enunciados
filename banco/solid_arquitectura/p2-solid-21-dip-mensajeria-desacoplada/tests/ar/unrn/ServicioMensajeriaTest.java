package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class ServicioMensajeriaTest {
    @Test
    @DisplayName("Reintenta hasta maxIntentos y logra enviar en el segundo intento")
    void reintentaYEnvia() {
        Map<String, Integer> intentos = new HashMap<>();
        CanalMensajeria canal = (d, m) -> {
            int n = intentos.merge(d, 1, Integer::sum);
            return d.equals("a@unrn.edu.ar") && n >= 2;
        };
        var servicio = new ServicioMensajeria(canal, 3);
        ResumenCampana res = servicio.enviarCampana(List.of("a@unrn.edu.ar", "b@unrn.edu.ar"), "Hola");
        assertEquals(new ResumenCampana(1, 1), res);
        assertEquals(2, intentos.get("a@unrn.edu.ar"));
        assertEquals(3, intentos.get("b@unrn.edu.ar"));
    }

    @Test
    @DisplayName("Destinatarios en blanco cuentan como fallidos sin invocar al canal")
    void destinatarioBlanco() {
        CanalMensajeria canal = (d, m) -> { throw new AssertionError("No debería invocarse"); };
        var servicio = new ServicioMensajeria(canal, 2);
        ResumenCampana res = servicio.enviarCampana(List.of("  "), "Aviso");
        assertEquals(new ResumenCampana(0, 1), res);
    }

    @Test
    @DisplayName("Valida maxIntentos menor a 1")
    void validaMaxIntentos() {
        assertThrows(IllegalArgumentException.class, () -> new ServicioMensajeria((d, m) -> true, 0));
    }

    @Test
    @DisplayName("Valida mensaje en blanco")
    void validaMensaje() {
        var servicio = new ServicioMensajeria((d, m) -> true, 1);
        assertThrows(IllegalArgumentException.class, () -> servicio.enviarCampana(List.of("a"), " "));
    }
}
