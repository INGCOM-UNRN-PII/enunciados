package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class FigurasLspTest {
    @Test
    @DisplayName("Sustitución polimórfica de todas las figuras en CalculadoraGeometrica")
    void sustitucionPolimorfica() {
        List<Figura> figuras = List.of(
                new Rectangulo(3, 4),
                new Cuadrado(5),
                new Circulo(1)
        );
        CalculadoraGeometrica calc = new CalculadoraGeometrica();
        assertEquals(12 + 25 + Math.PI, calc.areaTotal(figuras), 0.0001);
        assertEquals(14 + 20 + 2 * Math.PI, calc.perimetroTotal(figuras), 0.0001);
    }

    @Test
    @DisplayName("Cuadrado y Rectángulo mantienen sus contratos propios")
    void contratosPropios() {
        Cuadrado c = new Cuadrado(6);
        assertEquals(6, c.lado());
        assertEquals(36, c.area(), 0.001);
        Rectangulo r = new Rectangulo(2, 5);
        assertEquals(10, r.area(), 0.001);
    }

    @Test
    @DisplayName("Rechaza dimensiones no positivas")
    void validaDimensiones() {
        assertThrows(IllegalArgumentException.class, () -> new Rectangulo(0, 5));
        assertThrows(IllegalArgumentException.class, () -> new Cuadrado(-2));
        assertThrows(IllegalArgumentException.class, () -> new Circulo(0));
    }

    @Test
    @DisplayName("Lista vacía retorna cero")
    void listaVacia() {
        CalculadoraGeometrica calc = new CalculadoraGeometrica();
        assertEquals(0.0, calc.areaTotal(List.of()), 0.001);
        assertEquals(0.0, calc.perimetroTotal(List.of()), 0.001);
    }
}
