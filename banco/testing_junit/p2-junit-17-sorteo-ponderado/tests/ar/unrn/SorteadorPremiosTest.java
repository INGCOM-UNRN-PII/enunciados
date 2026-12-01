package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SorteadorPremiosTest {

    @ParameterizedTest(name = "Fracción {0} -> gana {1}")
    @CsvSource({
            "0.0, Ana",
            "0.09, Ana",
            "0.10, Bruno",
            "0.39, Bruno",
            "0.40, Carla",
            "0.999, Carla"
    })
    @DisplayName("Selecciona ganador determinísticamente según peso de boletos")
    void sorteoPonderado(double fraccion, String esperado) {
        List<Participante> lista = List.of(
                new Participante("Ana", 1),
                new Participante("Bruno", 3),
                new Participante("Carla", 6)
        );
        SorteadorPremios sorteador = new SorteadorPremios(() -> fraccion);
        assertEquals(esperado, sorteador.sortear(lista));
    }

    @Test
    @DisplayName("Rechaza lista vacía o nula")
    void listaVaciaONula() {
        SorteadorPremios sorteador = new SorteadorPremios(() -> 0.5);
        assertThrows(IllegalStateException.class, () -> sorteador.sortear(List.of()));
        assertThrows(IllegalStateException.class, () -> sorteador.sortear(null));
    }

    @Test
    @DisplayName("Rechaza fracción fuera de rango [0, 1)")
    void fraccionFueraDeRango() {
        List<Participante> lista = List.of(new Participante("Ana", 1));
        assertThrows(IllegalStateException.class, () -> new SorteadorPremios(() -> -0.1).sortear(lista));
        assertThrows(IllegalStateException.class, () -> new SorteadorPremios(() -> 1.0).sortear(lista));
    }

    @Test
    @DisplayName("Valida invariantes de Participante y fuente nula")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new SorteadorPremios(null));
        assertThrows(IllegalArgumentException.class, () -> new Participante("", 1));
        assertThrows(IllegalArgumentException.class, () -> new Participante("Ana", 0));
    }
}
