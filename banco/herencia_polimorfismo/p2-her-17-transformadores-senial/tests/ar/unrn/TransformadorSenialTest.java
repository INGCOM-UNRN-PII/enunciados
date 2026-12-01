package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransformadorSenialTest {
    @Test
    @DisplayName("Amplificador multiplica sin mutar el arreglo original")
    void amplificador() {
        double[] original = {1.0, -2.0, 0.5};
        TransformadorSenial amp = new Amplificador(2.0);
        double[] res = amp.transformar(original);
        assertArrayEquals(new double[]{2.0, -4.0, 1.0}, res, 0.001);
        assertArrayEquals(new double[]{1.0, -2.0, 0.5}, original, 0.001);
    }

    @Test
    @DisplayName("Recortador de picos limita valores extremos")
    void recortador() {
        TransformadorSenial rec = new RecortadorPicos(1.5);
        assertArrayEquals(new double[]{1.5, -1.5, 0.8}, rec.transformar(new double[]{3.0, -2.0, 0.8}), 0.001);
    }

    @Test
    @DisplayName("Normalizador escala por máximo absoluto y tolera señal en cero")
    void normalizador() {
        TransformadorSenial norm = new NormalizadorMax();
        assertArrayEquals(new double[]{0.5, -1.0, 0.0}, norm.transformar(new double[]{2.0, -4.0, 0.0}), 0.001);
        assertArrayEquals(new double[]{0.0, 0.0}, norm.transformar(new double[]{0.0, 0.0}), 0.001);
    }

    @Test
    @DisplayName("Rechaza muestras vacías, nulas o parámetros inválidos")
    void validaciones() {
        TransformadorSenial norm = new NormalizadorMax();
        assertThrows(IllegalArgumentException.class, () -> norm.transformar(null));
        assertThrows(IllegalArgumentException.class, () -> norm.transformar(new double[]{}));
        assertThrows(IllegalArgumentException.class, () -> new Amplificador(0));
        assertThrows(IllegalArgumentException.class, () -> new RecortadorPicos(-1));
    }
}
