package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class AlmacenCuentasBinarioTest {
    @TempDir Path tempDir;

    @Test
    @DisplayName("Escribe y lee registros en acceso aleatorio por índice")
    void accesoAleatorio() throws IOException {
        var almacen = new AlmacenCuentasBinario(tempDir.resolve("cuentas.bin"));
        var c0 = new CuentaBinaria(100, 250.5, true);
        var c1 = new CuentaBinaria(200, 900.0, false);
        almacen.escribirEnPosicion(0, c0);
        almacen.escribirEnPosicion(1, c1);

        assertEquals(2, almacen.cantidadRegistros());
        assertEquals(Optional.of(c1), almacen.leerEnPosicion(1));
        assertEquals(Optional.of(c0), almacen.leerEnPosicion(0));
    }

    @Test
    @DisplayName("Sobrescribe un registro existente sin afectar los demás")
    void sobrescribeRegistro() throws IOException {
        var almacen = new AlmacenCuentasBinario(tempDir.resolve("cuentas.bin"));
        almacen.escribirEnPosicion(0, new CuentaBinaria(1, 10.0, true));
        almacen.escribirEnPosicion(1, new CuentaBinaria(2, 20.0, true));
        almacen.escribirEnPosicion(0, new CuentaBinaria(1, 99.0, false));

        assertEquals(new CuentaBinaria(1, 99.0, false), almacen.leerEnPosicion(0).orElseThrow());
        assertEquals(new CuentaBinaria(2, 20.0, true), almacen.leerEnPosicion(1).orElseThrow());
    }

    @Test
    @DisplayName("Índice fuera de rango devuelve Optional.empty()")
    void fueraDeRango() throws IOException {
        var almacen = new AlmacenCuentasBinario(tempDir.resolve("cuentas.bin"));
        assertEquals(0, almacen.cantidadRegistros());
        assertTrue(almacen.leerEnPosicion(0).isEmpty());
    }

    @Test
    @DisplayName("Índice negativo lanza IllegalArgumentException")
    void indiceNegativo() {
        var almacen = new AlmacenCuentasBinario(tempDir.resolve("cuentas.bin"));
        assertThrows(IllegalArgumentException.class, () -> almacen.leerEnPosicion(-1));
        assertThrows(IllegalArgumentException.class, () -> almacen.escribirEnPosicion(-1, new CuentaBinaria(1, 0, true)));
    }
}
