package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PorcentajeTest {
    @Test
    @DisplayName("Aplica porcentaje y calcula complemento sin mutar")
    void aplicarYComplemento() {
        Porcentaje iva = Porcentaje.deEntero(21);
        assertEquals(2100, iva.aplicarA(10_000));
        assertEquals(Porcentaje.deEntero(79), iva.complemento());
        assertEquals(2100, iva.puntosBasicos());
    }

    @Test
    @DisplayName("Suma porcentajes dentro del rango permitido")
    void sumarPorcentajes() {
        Porcentaje a = Porcentaje.dePuntosBasicos(1550);
        Porcentaje b = Porcentaje.deEntero(10);
        assertEquals(Porcentaje.dePuntosBasicos(2550), a.sumar(b));
    }

    @Test
    @DisplayName("Rechaza suma mayor a 100% y valores inválidos")
    void rechazaInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> Porcentaje.deEntero(-1));
        assertThrows(IllegalArgumentException.class, () -> Porcentaje.dePuntosBasicos(10001));
        Porcentaje p80 = Porcentaje.deEntero(80);
        Porcentaje p30 = Porcentaje.deEntero(30);
        assertThrows(IllegalArgumentException.class, () -> p80.sumar(p30));
        assertThrows(IllegalArgumentException.class, () -> p80.aplicarA(-5));
    }

    @Test
    @DisplayName("Igualdad y hashCode por valor")
    void igualdad() {
        assertEquals(Porcentaje.deEntero(15), Porcentaje.dePuntosBasicos(1500));
        assertEquals(Porcentaje.deEntero(15).hashCode(), Porcentaje.dePuntosBasicos(1500).hashCode());
    }
}
