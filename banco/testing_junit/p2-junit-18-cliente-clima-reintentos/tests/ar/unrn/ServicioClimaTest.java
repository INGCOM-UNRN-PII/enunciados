package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class ServicioClimaTest {

    @Nested
    @DisplayName("Respuestas exitosas y reintentos")
    class ExitosYReintentos {
        @Test
        @DisplayName("Devuelve temperatura tras reintentar un fallo transitorio")
        void exitoEnSegundoIntento() throws ClimaException {
            AtomicInteger intentos = new AtomicInteger();
            ClienteHttp stub = url -> {
                assertEquals("https://api.clima.local/Bariloche", url);
                if (intentos.incrementAndGet() == 1) {
                    throw new IOException("timeout");
                }
                return "TEMP:12.5";
            };
            ServicioClima servicio = new ServicioClima(stub, 3);
            assertEquals(12.5, servicio.obtenerTemperatura("Bariloche"), 1e-6);
            assertEquals(2, intentos.get());
        }

        @Test
        @DisplayName("Lanza ClimaException con causa IOException al agotar reintentos")
        void agotaReintentos() {
            AtomicInteger intentos = new AtomicInteger();
            ClienteHttp stub = url -> {
                intentos.incrementAndGet();
                throw new IOException("sin conexión");
            };
            ServicioClima servicio = new ServicioClima(stub, 2);
            ClimaException ex = assertThrows(ClimaException.class, () -> servicio.obtenerTemperatura("Viedma"));
            assertInstanceOf(IOException.class, ex.getCause());
            assertEquals(2, intentos.get());
        }
    }

    @Nested
    @DisplayName("Errores de formato y precondiciones")
    class FormatoYPrecondiciones {
        @Test
        @DisplayName("No reintenta si la respuesta tiene formato inválido")
        void formatoInvalidoNoReintenta() {
            AtomicInteger intentos = new AtomicInteger();
            ServicioClima servicio = new ServicioClima(url -> {
                intentos.incrementAndGet();
                return "BAD_PAYLOAD";
            }, 3);
            assertThrows(ClimaException.class, () -> servicio.obtenerTemperatura("Roca"));
            assertEquals(1, intentos.get());
        }

        @Test
        @DisplayName("Valida constructor y parámetro ciudad")
        void precondiciones() {
            assertThrows(IllegalArgumentException.class, () -> new ServicioClima(null, 1));
            assertThrows(IllegalArgumentException.class, () -> new ServicioClima(u -> "TEMP:10", 0));
            ServicioClima servicio = new ServicioClima(u -> "TEMP:10", 1);
            assertThrows(IllegalArgumentException.class, () -> servicio.obtenerTemperatura(" "));
        }
    }
}
