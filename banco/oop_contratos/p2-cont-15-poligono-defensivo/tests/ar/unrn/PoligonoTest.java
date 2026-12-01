package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PoligonoTest {
    @Test
    @DisplayName("Calcula perímetro de triángulo rectángulo 3-4-5")
    void perimetroTriangulo() {
        Poligono tri = new Poligono(List.of(
                new Punto2D(0, 0),
                new Punto2D(3, 0),
                new Punto2D(0, 4)
        ));
        assertEquals(3, tri.cantidadVertices());
        assertEquals(12.0, tri.perimetro(), 0.001);
    }

    @Test
    @DisplayName("Copia defensiva protege contra mutación externa")
    void copiaDefensiva() {
        List<Punto2D> entrada = new ArrayList<>(List.of(
                new Punto2D(0, 0), new Punto2D(1, 0), new Punto2D(0, 1)
        ));
        Poligono p = new Poligono(entrada);
        entrada.clear();
        assertEquals(3, p.cantidadVertices());
        assertThrows(UnsupportedOperationException.class, () -> p.vertices().add(new Punto2D(2, 2)));
    }

    @Test
    @DisplayName("Trasladar conserva perímetro y retorna nueva instancia")
    void trasladar() {
        Poligono p = new Poligono(List.of(
                new Punto2D(0, 0), new Punto2D(2, 0), new Punto2D(2, 2), new Punto2D(0, 2)
        ));
        Poligono p2 = p.trasladar(10, -5);
        assertEquals(8.0, p2.perimetro(), 0.001);
        assertNotEquals(p, p2);
    }

    @Test
    @DisplayName("Rechaza menos de 3 vértices o vértices nulos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new Poligono(List.of(new Punto2D(0, 0), new Punto2D(1, 1))));
        assertThrows(IllegalArgumentException.class, () -> new Poligono(Arrays.asList(
                new Punto2D(0, 0), null, new Punto2D(1, 1)
        )));
    }
}
