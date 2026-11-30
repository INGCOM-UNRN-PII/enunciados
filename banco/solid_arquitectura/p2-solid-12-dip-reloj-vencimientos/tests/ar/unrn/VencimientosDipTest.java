package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class VencimientosDipTest {
    @Test
    @DisplayName("Cuota no está vencida el mismo día del vencimiento")
    void mismoDiaNoVencida() {
        RelojFijo reloj = new RelojFijo(LocalDate.of(2026, 5, 10));
        GestorVencimientos gestor = new GestorVencimientos(reloj);
        Cuota c = new Cuota("C1", 1000.0, LocalDate.of(2026, 5, 10));

        assertFalse(gestor.estaVencida(c));
        assertEquals(1000.0, gestor.calcularMontoConRecargo(c, 0.01), 0.001);
    }

    @Test
    @DisplayName("Al avanzar días calcula recargo por mora determinísticamente")
    void calculaRecargoAlAvanzar() {
        RelojFijo reloj = new RelojFijo(LocalDate.of(2026, 5, 10));
        GestorVencimientos gestor = new GestorVencimientos(reloj);
        Cuota c = new Cuota("C1", 1000.0, LocalDate.of(2026, 5, 10));

        reloj.avanzarDias(5);
        assertTrue(gestor.estaVencida(c));
        assertEquals(1050.0, gestor.calcularMontoConRecargo(c, 0.01), 0.001);
    }

    @Test
    @DisplayName("Filtra únicamente las cuotas vencidas")
    void filtraVencidas() {
        RelojFijo reloj = new RelojFijo(LocalDate.of(2026, 5, 15));
        GestorVencimientos gestor = new GestorVencimientos(reloj);
        Cuota c1 = new Cuota("C1", 100, LocalDate.of(2026, 5, 10));
        Cuota c2 = new Cuota("C2", 200, LocalDate.of(2026, 5, 20));
        assertEquals(List.of(c1), gestor.filtrarVencidas(List.of(c1, c2)));
    }

    @Test
    @DisplayName("Valida parámetros negativos")
    void validaNegativos() {
        RelojFijo reloj = new RelojFijo(LocalDate.of(2026, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> reloj.avanzarDias(-1));
        assertThrows(IllegalArgumentException.class, () -> new Cuota("C", -10, LocalDate.now()));
    }
}
