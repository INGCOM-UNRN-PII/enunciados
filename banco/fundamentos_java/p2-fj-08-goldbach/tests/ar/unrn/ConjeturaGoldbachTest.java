package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConjeturaGoldbachTest {
    @Test
    @DisplayName("Descompone el caso mínimo par = 4")
    void casoMinimo() {
        assertArrayEquals(new int[]{2, 2}, ConjeturaGoldbach.descomponer(4));
    }

    @Test
    @DisplayName("Elige el menor primo p posible")
    void menorPrimo() {
        assertArrayEquals(new int[]{3, 7}, ConjeturaGoldbach.descomponer(10));
        assertArrayEquals(new int[]{3, 97}, ConjeturaGoldbach.descomponer(100));
    }

    @Test
    @DisplayName("Rechaza impares")
    void rechazaImpares() {
        assertThrows(IllegalArgumentException.class, () -> ConjeturaGoldbach.descomponer(7));
        assertThrows(IllegalArgumentException.class, () -> ConjeturaGoldbach.descomponer(99));
    }

    @Test
    @DisplayName("Rechaza pares menores o iguales a 2")
    void rechazaMenoresOIgualesA2() {
        assertThrows(IllegalArgumentException.class, () -> ConjeturaGoldbach.descomponer(2));
        assertThrows(IllegalArgumentException.class, () -> ConjeturaGoldbach.descomponer(0));
        assertThrows(IllegalArgumentException.class, () -> ConjeturaGoldbach.descomponer(-8));
    }
}
