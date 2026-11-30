package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FigurasTest {

    @Test
    @DisplayName("Calcula área y perímetro de cada subclase")
    void areaYPerimetroIndividual() {
        Figura r = new Rectangulo(4, 5);
        Figura t = new TrianguloRectangulo(3, 4);
        Figura c = new Circulo(1);
        assertAll(
            () -> assertEquals(20.0, r.area(), 0.001),
            () -> assertEquals(18.0, r.perimetro(), 0.001),
            () -> assertEquals(6.0, t.area(), 0.001),
            () -> assertEquals(12.0, t.perimetro(), 0.001),
            () -> assertEquals(Math.PI, c.area(), 0.001)
        );
    }

    @Test
    @DisplayName("CalculadoraGeometrica suma áreas polimórficamente")
    void areaTotalPolimorfica() {
        CalculadoraGeometrica calc = new CalculadoraGeometrica();
        List<Figura> figuras = List.of(new Rectangulo(2, 3), new TrianguloRectangulo(3, 4));
        assertEquals(12.0, calc.areaTotal(figuras), 0.001);
        assertEquals("Rectángulo", calc.mayorArea(figuras).nombre());
    }

    @Test
    @DisplayName("Rechaza dimensiones no positivas")
    void rechazaDimensionesInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> new Circulo(0));
        assertThrows(IllegalArgumentException.class, () -> new Rectangulo(-1, 2));
    }

    @Test
    @DisplayName("mayorArea lanza excepción con lista vacía")
    void mayorAreaListaVacia() {
        CalculadoraGeometrica calc = new CalculadoraGeometrica();
        assertThrows(IllegalArgumentException.class, () -> calc.mayorArea(List.of()));
    }
}
