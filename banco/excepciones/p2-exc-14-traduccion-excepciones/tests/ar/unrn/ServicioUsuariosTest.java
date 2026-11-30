package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

class ServicioUsuariosTest {
    @Test
    @DisplayName("Lee edad válida desde el repositorio")
    void edadValida() {
        ServicioUsuarios srv = new ServicioUsuarios(id -> " 25 ");
        assertEquals(25, srv.leerEdad("u1"));
    }

    @Test
    @DisplayName("Traduce IOException a AccesoDatosException preservando causa")
    void traduceIOException() {
        ServicioUsuarios srv = new ServicioUsuarios(id -> { throw new IOException("Disco lleno"); });
        AccesoDatosException ex = assertThrows(AccesoDatosException.class, () -> srv.leerEdad("u1"));
        assertInstanceOf(IOException.class, ex.getCause());
    }

    @Test
    @DisplayName("Traduce NumberFormatException a AccesoDatosException preservando causa")
    void traduceNumberFormat() {
        ServicioUsuarios srv = new ServicioUsuarios(id -> "veinticinco");
        AccesoDatosException ex = assertThrows(AccesoDatosException.class, () -> srv.leerEdad("u1"));
        assertInstanceOf(NumberFormatException.class, ex.getCause());
    }

    @Test
    @DisplayName("Rechaza repositorio nulo y edad negativa")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ServicioUsuarios(null));
        ServicioUsuarios srv = new ServicioUsuarios(id -> "-3");
        assertThrows(AccesoDatosException.class, () -> srv.leerEdad("u1"));
    }
}
