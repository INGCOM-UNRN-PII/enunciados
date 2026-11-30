package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordenadaTest {

    @Test
    @DisplayName("Distancia a sí misma es 0")
    void distanciaCero() {
        Coordenada viedma = new Coordenada(-40.8135, -62.9967);
        assertEquals(0.0, viedma.distanciaKmHasta(viedma), 1e-6);
    }

    @Test
    @DisplayName("Calcula distancia aproximada entre Viedma y Bariloche")
    void distanciaViedmaBariloche() {
        Coordenada viedma = new Coordenada(-40.8135, -62.9967);
        Coordenada bariloche = new Coordenada(-41.1335, -71.3103);
        double km = viedma.distanciaKmHasta(bariloche);
        assertTrue(km > 690.0 && km < 710.0, "Distancia esperada ~698 km, fue: " + km);
    }

    @Test
    @DisplayName("Rechaza latitudes y longitudes fuera de rango")
    void rechazaFueraDeRango() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> new Coordenada(-90.1, 0)),
            () -> assertThrows(IllegalArgumentException.class, () -> new Coordenada(90.1, 0)),
            () -> assertThrows(IllegalArgumentException.class, () -> new Coordenada(0, -180.1)),
            () -> assertThrows(IllegalArgumentException.class, () -> new Coordenada(0, 180.1))
        );
    }

    @Test
    @DisplayName("Acepta extremos válidos del rango")
    void extremosValidos() {
        Coordenada c = new Coordenada(-90.0, 180.0);
        assertEquals(-90.0, c.latitud());
        assertEquals(180.0, c.longitud());
    }
}
