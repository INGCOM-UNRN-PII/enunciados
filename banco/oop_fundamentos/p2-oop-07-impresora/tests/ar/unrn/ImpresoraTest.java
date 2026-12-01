package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ImpresoraTest {
    @Test
    @DisplayName("Imprime páginas descontando hojas y tinta")
    void imprimirCorrectamente() {
        Impresora imp = new Impresora(50);
        imp.cargarHojas(30);
        imp.imprimir(12);
        assertEquals(18, imp.hojasDisponibles());
        assertEquals(88, imp.nivelTinta());
        assertEquals(12, imp.totalPaginasImpresas());
    }

    @Test
    @DisplayName("Cargar hojas y recargar tinta respetan los topes")
    void topesDeCarga() {
        Impresora imp = new Impresora(40);
        imp.cargarHojas(100);
        assertEquals(40, imp.hojasDisponibles());
        imp.imprimir(25);
        imp.recargarTinta(50);
        assertEquals(100, imp.nivelTinta());
    }

    @Test
    @DisplayName("Atasco impide imprimir hasta desatascar")
    void atascoYDesatasco() {
        Impresora imp = new Impresora(20);
        imp.cargarHojas(10);
        imp.simularAtasco();
        assertTrue(imp.estaAtascada());
        assertThrows(IllegalStateException.class, () -> imp.imprimir(2));
        imp.desatascar();
        imp.imprimir(2);
        assertEquals(8, imp.hojasDisponibles());
    }

    @Test
    @DisplayName("Falla si faltan insumos sin descontar parcialmente")
    void insumosInsuficientes() {
        Impresora imp = new Impresora(10);
        imp.cargarHojas(5);
        assertThrows(IllegalStateException.class, () -> imp.imprimir(6));
        assertEquals(5, imp.hojasDisponibles());
        assertEquals(100, imp.nivelTinta());
    }
}
