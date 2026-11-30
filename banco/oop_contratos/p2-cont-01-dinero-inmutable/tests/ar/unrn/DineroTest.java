package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DineroTest {

    @Test
    @DisplayName("Sumar y restar devuelven nuevas instancias sin mutar las originales")
    void inmutabilidadEnOperaciones() {
        Dinero d1 = Dinero.deCentavos(1000, Moneda.ARS);
        Dinero d2 = Dinero.deCentavos(350, Moneda.ARS);
        Dinero suma = d1.sumar(d2);
        Dinero resta = d1.restar(d2);

        assertAll(
            () -> assertEquals(1000, d1.centavos()),
            () -> assertEquals(1350, suma.centavos()),
            () -> assertEquals(650, resta.centavos())
        );
    }

    @Test
    @DisplayName("equals y hashCode comparan por valor y moneda")
    void igualdadPorValor() {
        Dinero a = Dinero.deCentavos(500, Moneda.USD);
        Dinero b = Dinero.deCentavos(500, Moneda.USD);
        Dinero c = Dinero.deCentavos(500, Moneda.EUR);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }

    @Test
    @DisplayName("Rechaza operar con monedas distintas o montos negativos")
    void rechazaContratosViolados() {
        Dinero ars = Dinero.deCentavos(100, Moneda.ARS);
        Dinero usd = Dinero.deCentavos(100, Moneda.USD);
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> Dinero.deCentavos(-1, Moneda.ARS)),
            () -> assertThrows(IllegalArgumentException.class, () -> ars.sumar(usd)),
            () -> assertThrows(IllegalArgumentException.class, () -> ars.restar(Dinero.deCentavos(200, Moneda.ARS)))
        );
    }

    @Test
    @DisplayName("Multiplicar por cero devuelve Dinero con 0 centavos")
    void multiplicarPorCero() {
        Dinero d = Dinero.deCentavos(750, Moneda.EUR).multiplicar(0);
        assertEquals(Dinero.deCentavos(0, Moneda.EUR), d);
    }
}
