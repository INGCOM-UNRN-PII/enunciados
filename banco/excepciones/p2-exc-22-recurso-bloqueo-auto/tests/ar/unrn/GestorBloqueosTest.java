package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestorBloqueosTest {

    @Test
    @DisplayName("Libera el bloqueo automáticamente al salir del try-with-resources")
    void liberacionAutomatica() {
        GestorBloqueos gestor = new GestorBloqueos();
        try (SesionBloqueo s = gestor.adquirir("archivo-1")) {
            assertTrue(gestor.estaBloqueado("archivo-1"));
            assertEquals("archivo-1:leer", s.operar("leer"));
        }
        assertFalse(gestor.estaBloqueado("archivo-1"));
    }

    @Test
    @DisplayName("Libera el bloqueo incluso si ocurre una excepción dentro del bloque")
    void liberaAnteExcepcion() {
        GestorBloqueos gestor = new GestorBloqueos();
        assertThrows(RuntimeException.class, () -> {
            try (SesionBloqueo s = gestor.adquirir("db")) {
                throw new RuntimeException("error interno");
            }
        });
        assertFalse(gestor.estaBloqueado("db"));
    }

    @Test
    @DisplayName("Impide doble adquisición simultánea y uso tras cierre")
    void dobleAdquisicionYUsoTrasCierre() {
        GestorBloqueos gestor = new GestorBloqueos();
        SesionBloqueo s = gestor.adquirir("caja");
        assertThrows(IllegalStateException.class, () -> gestor.adquirir("caja"));

        s.close();
        s.close();
        assertTrue(s.estaCerrada());
        assertThrows(IllegalStateException.class, () -> s.operar("abrir"));
    }

    @Test
    @DisplayName("Rechaza recurso inválido")
    void recursoInvalido() {
        GestorBloqueos gestor = new GestorBloqueos();
        assertThrows(IllegalArgumentException.class, () -> gestor.adquirir(" "));
    }
}
