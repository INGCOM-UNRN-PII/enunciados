package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JuegoDeLaVidaTest {
    @Test
    @DisplayName("Oscilador blinker alterna entre horizontal y vertical")
    void blinker() {
        boolean[][] gen0 = {
            {false, false, false, false, false},
            {false, false, true,  false, false},
            {false, false, true,  false, false},
            {false, false, true,  false, false},
            {false, false, false, false, false}
        };
        boolean[][] gen1 = JuegoDeLaVida.siguienteGeneracion(gen0);
        assertTrue(gen1[2][1] && gen1[2][2] && gen1[2][3]);
        assertFalse(gen1[1][2] || gen1[3][2]);

        boolean[][] gen2 = JuegoDeLaVida.siguienteGeneracion(gen1);
        assertArrayEquals(gen0, gen2);
    }

    @Test
    @DisplayName("Bloque 2x2 es naturaleza muerta (estable)")
    void bloqueEstable() {
        boolean[][] bloque = {
            {true, true, false},
            {true, true, false},
            {false, false, false}
        };
        assertArrayEquals(bloque, JuegoDeLaVida.siguienteGeneracion(bloque));
    }

    @Test
    @DisplayName("Cuenta vecinas vivas en bordes y centro")
    void vecinas() {
        boolean[][] t = {{true, true}, {false, true}};
        assertEquals(2, JuegoDeLaVida.contarVecinasVivas(t, 0, 0));
        assertEquals(3, JuegoDeLaVida.contarVecinasVivas(t, 1, 0));
    }

    @Test
    @DisplayName("Rechaza tablero inválido o coordenadas fuera de rango")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> JuegoDeLaVida.siguienteGeneracion(null));
        assertThrows(IllegalArgumentException.class, () -> JuegoDeLaVida.contarVecinasVivas(new boolean[][]{{true}}, 1, 0));
    }
}
