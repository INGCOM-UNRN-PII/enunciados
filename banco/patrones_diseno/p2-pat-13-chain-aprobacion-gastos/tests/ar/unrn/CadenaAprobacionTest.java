package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CadenaAprobacionTest {
    private AprobadorGasto crearCadena() {
        AprobadorGasto sup = new Supervisor();
        sup.establecerSiguiente(new Gerente()).establecerSiguiente(new Director());
        return sup;
    }

    @Test
    @DisplayName("Supervisor aprueba hasta 1000, Gerente hasta 5000, Director hasta 20000")
    void nivelesAprobacion() {
        AprobadorGasto cadena = crearCadena();
        assertEquals("Aprobado por Supervisor", cadena.procesar(new SolicitudGasto("Insumos", 1000)));
        assertEquals("Aprobado por Gerente", cadena.procesar(new SolicitudGasto("Monitor", 3500)));
        assertEquals("Aprobado por Director", cadena.procesar(new SolicitudGasto("Servidor", 20000)));
    }

    @Test
    @DisplayName("Rechaza montos que superan toda la cadena")
    void rechazaMontoExcedido() {
        AprobadorGasto cadena = crearCadena();
        assertEquals("RECHAZADO: excede límites de aprobación", cadena.procesar(new SolicitudGasto("Auto", 25000)));
    }

    @Test
    @DisplayName("Cadena corta rechaza si no hay siguiente")
    void cadenaCorta() {
        AprobadorGasto sup = new Supervisor();
        assertEquals("RECHAZADO: excede límites de aprobación", sup.procesar(new SolicitudGasto("PC", 2000)));
    }

    @Test
    @DisplayName("Valida datos de SolicitudGasto")
    void validaSolicitud() {
        assertThrows(IllegalArgumentException.class, () -> new SolicitudGasto("", 100));
        assertThrows(IllegalArgumentException.class, () -> new SolicitudGasto("Pago", 0));
    }
}
