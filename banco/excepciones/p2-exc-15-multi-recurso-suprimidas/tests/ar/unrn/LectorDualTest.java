package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LectorDualTest {

    private static class CanalStub implements CanalDatos {
        private final String nombre;
        private final String dato;
        private final boolean fallaLeer;
        private final boolean fallaCerrar;
        private final List<String> ordenCierre;

        CanalStub(String nombre, String dato, boolean fallaLeer, boolean fallaCerrar, List<String> ordenCierre) {
            this.nombre = nombre;
            this.dato = dato;
            this.fallaLeer = fallaLeer;
            this.fallaCerrar = fallaCerrar;
            this.ordenCierre = ordenCierre;
        }

        @Override
        public String leer() throws IOException {
            if (fallaLeer) {
                throw new IOException("Error leyendo " + nombre);
            }
            return dato;
        }

        @Override
        public void close() throws IOException {
            ordenCierre.add(nombre);
            if (fallaCerrar) {
                throw new IOException("Error cerrando " + nombre);
            }
        }
    }

    @Test
    @DisplayName("Lee ambos canales y cierra en orden inverso")
    void lecturaExitosaYCierreInverso() throws IOException {
        List<String> cierres = new ArrayList<>();
        LectorDual lector = new LectorDual();

        ResultadoLectura res = lector.leerCombinado(
                () -> new CanalStub("A", "uno", false, false, cierres),
                () -> new CanalStub("B", "dos", false, false, cierres)
        );

        assertEquals("uno|dos", res.contenido());
        assertTrue(res.suprimidas().isEmpty());
        assertEquals(List.of("B", "A"), cierres);
    }

    @Test
    @DisplayName("Captura excepciones suprimidas cuando fallan lectura y ambos cierres")
    void excepcionesSuprimidasMultiples() {
        List<String> cierres = new ArrayList<>();
        LectorDual lector = new LectorDual();

        IOException ex = assertThrows(IOException.class, () ->
                lector.leerCombinado(
                        () -> new CanalStub("A", "uno", true, true, cierres),
                        () -> new CanalStub("B", "dos", false, true, cierres)
                )
        );

        assertEquals("Error leyendo A", ex.getMessage());
        assertEquals(2, ex.getSuppressed().length);
        assertEquals("Error cerrando B", ex.getSuppressed()[0].getMessage());
        assertEquals("Error cerrando A", ex.getSuppressed()[1].getMessage());
        assertEquals(List.of("B", "A"), cierres);
    }

    @Test
    @DisplayName("contarSuprimidasAlFallar devuelve cantidad exacta o 0 si no falla")
    void contarSuprimidas() {
        List<String> cierres = new ArrayList<>();
        LectorDual lector = new LectorDual();

        assertEquals(0, lector.contarSuprimidasAlFallar(
                () -> new CanalStub("A", "ok", false, false, cierres),
                () -> new CanalStub("B", "ok", false, false, cierres)
        ));

        assertEquals(1, lector.contarSuprimidasAlFallar(
                () -> new CanalStub("A", "ok", true, false, cierres),
                () -> new CanalStub("B", "ok", false, true, cierres)
        ));
    }

    @Test
    @DisplayName("Rechaza proveedores nulos con IllegalArgumentException")
    void proveedoresNulos() {
        LectorDual lector = new LectorDual();
        assertThrows(IllegalArgumentException.class, () -> lector.leerCombinado(null, () -> null));
        assertThrows(IllegalArgumentException.class, () -> lector.leerCombinado(() -> null, null));
    }
}
