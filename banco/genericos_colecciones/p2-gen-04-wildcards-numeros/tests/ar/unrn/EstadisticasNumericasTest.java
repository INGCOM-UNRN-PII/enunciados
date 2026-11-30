package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EstadisticasNumericasTest {

    @Test
    @DisplayName("Acepta List<Integer> y List<Double> mediante ? extends Number")
    void sumarYPromedioSubtipos() {
        List<Integer> enteros = List.of(2, 4, 6);
        List<Double> decimales = List.of(1.5, 2.5);
        assertEquals(12.0, EstadisticasNumericas.sumar(enteros), 0.001);
        assertEquals(4.0, EstadisticasNumericas.promedio(enteros), 0.001);
        assertEquals(4.0, EstadisticasNumericas.sumar(decimales), 0.001);
        assertEquals(2.0, EstadisticasNumericas.promedio(decimales), 0.001);
    }

    @Test
    @DisplayName("copiar permite copiar List<Integer> en List<Number>")
    void copiarPecs() {
        List<Integer> origen = List.of(10, 20);
        List<Number> destino = new ArrayList<>();
        EstadisticasNumericas.copiar(origen, destino);
        assertIterableEquals(List.of(10, 20), destino);
    }

    @Test
    @DisplayName("sumar lista vacía devuelve 0.0")
    void sumarVacia() {
        assertEquals(0.0, EstadisticasNumericas.sumar(List.<Integer>of()), 0.001);
    }

    @Test
    @DisplayName("promedio lanza excepción con lista vacía")
    void promedioVacia() {
        assertThrows(IllegalArgumentException.class, () -> EstadisticasNumericas.promedio(List.of()));
    }
}
