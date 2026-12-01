package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class EvaluadorFraudeTest {
    @Test
    @DisplayName("Bloquea transacción cuando supera el umbral acumulando reglas")
    void bloqueaPorAcumulacion() {
        var evaluador = new EvaluadorFraude(List.of(
                new ReglaMontoAlto(1000, 40),
                new ReglaHorarioNocturno(0, 5, 30),
                new ReglaPaisRestringido(Set.of("XX"), 50)
        ), 70);
        ResultadoFraude res = evaluador.evaluar(new Transaccion("T1", 1500, 3, "AR"));
        assertEquals(70, res.puntajeTotal());
        assertTrue(res.bloqueada());
        assertEquals(List.of("MONTO_ALTO", "HORARIO_NOCTURNO"), res.reglasDisparadas());
    }

    @Test
    @DisplayName("Aprueba transacción sin reglas disparadas")
    void apruebaSinRiesgo() {
        var evaluador = new EvaluadorFraude(List.of(new ReglaMontoAlto(1000, 40)), 50);
        ResultadoFraude res = evaluador.evaluar(new Transaccion("T2", 500, 14, "AR"));
        assertEquals(0, res.puntajeTotal());
        assertFalse(res.bloqueada());
        assertTrue(res.reglasDisparadas().isEmpty());
    }

    @Test
    @DisplayName("Permite agregar regla personalizada sin modificar EvaluadorFraude")
    void extensibilidadOcp() {
        ReglaFraude reglaCustom = new ReglaFraude() {
            @Override public int puntajeRiesgo(Transaccion tx) { return 80; }
            @Override public String nombre() { return "CUSTOM"; }
        };
        var evaluador = new EvaluadorFraude(List.of(reglaCustom), 80);
        ResultadoFraude res = evaluador.evaluar(new Transaccion("T3", 10, 12, "AR"));
        assertTrue(res.bloqueada());
        assertEquals(List.of("CUSTOM"), res.reglasDisparadas());
    }

    @Test
    @DisplayName("Valida invariantes de Transaccion")
    void validaTransaccion() {
        assertThrows(IllegalArgumentException.class, () -> new Transaccion("T4", 0, 10, "AR"));
        assertThrows(IllegalArgumentException.class, () -> new Transaccion("T4", 10, 24, "AR"));
    }
}
