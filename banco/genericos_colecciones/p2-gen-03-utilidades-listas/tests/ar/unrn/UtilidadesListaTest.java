package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UtilidadesListaTest {

    @Test
    @DisplayName("filtrar devuelve solo los elementos que cumplen el predicado")
    void filtrar() {
        List<Integer> nums = List.of(1, 2, 3, 4, 5);
        assertIterableEquals(List.of(2, 4), UtilidadesLista.filtrar(nums, n -> n % 2 == 0));
    }

    @Test
    @DisplayName("mapear transforma de un tipo T a R")
    void mapear() {
        List<String> palabras = List.of("hola", "mundo");
        assertIterableEquals(List.of(4, 5), UtilidadesLista.mapear(palabras, String::length));
    }

    @Test
    @DisplayName("sinDuplicadosPreservandoOrden conserva la primera aparición")
    void sinDuplicados() {
        List<String> entrada = List.of("b", "a", "b", "c", "a");
        assertIterableEquals(List.of("b", "a", "c"), UtilidadesLista.sinDuplicadosPreservandoOrden(entrada));
    }

    @Test
    @DisplayName("Rechaza argumentos nulos")
    void rechazaNulos() {
        assertThrows(NullPointerException.class, () -> UtilidadesLista.filtrar(null, x -> true));
        assertThrows(NullPointerException.class, () -> UtilidadesLista.mapear(List.of(1), null));
    }
}
