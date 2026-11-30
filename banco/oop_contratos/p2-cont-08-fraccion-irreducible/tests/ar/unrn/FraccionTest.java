package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FraccionTest {

    @Test
    @DisplayName("Simplifica automáticamente y normaliza el signo en el numerador")
    void simplificacionYSigno() {
        Fraccion f = new Fraccion(6, -8);
        assertEquals(-3, f.numerador());
        assertEquals(4, f.denominador());
        assertEquals(new Fraccion(-3, 4), f);
    }

    @Test
    @DisplayName("Operaciones aritméticas devuelven fracciones irreducibles")
    void operaciones() {
        Fraccion a = new Fraccion(1, 2);
        Fraccion b = new Fraccion(1, 3);
        assertAll(
            () -> assertEquals(new Fraccion(5, 6), a.sumar(b)),
            () -> assertEquals(new Fraccion(1, 6), a.restar(b)),
            () -> assertEquals(new Fraccion(1, 6), a.multiplicar(b)),
            () -> assertEquals(new Fraccion(3, 2), a.dividir(b))
        );
    }

    @Test
    @DisplayName("Fracción cero siempre tiene denominador 1")
    void fraccionCero() {
        Fraccion cero = new Fraccion(0, -5);
        assertEquals(0, cero.numerador());
        assertEquals(1, cero.denominador());
    }

    @Test
    @DisplayName("Rechaza denominador cero y división por cero")
    void rechazaCero() {
        assertThrows(IllegalArgumentException.class, () -> new Fraccion(1, 0));
        assertThrows(IllegalArgumentException.class, () -> new Fraccion(1, 2).dividir(new Fraccion(0, 1)));
    }
}
