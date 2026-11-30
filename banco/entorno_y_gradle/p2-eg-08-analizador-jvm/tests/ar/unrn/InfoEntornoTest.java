package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InfoEntornoTest {
    @Test
    @DisplayName("Clasifica sistemas operativos principales")
    void clasificaSO() {
        assertEquals("LINUX", InfoEntorno.clasificarSistemaOperativo("Linux"));
        assertEquals("WINDOWS", InfoEntorno.clasificarSistemaOperativo("Windows 11"));
        assertEquals("MACOS", InfoEntorno.clasificarSistemaOperativo("Mac OS X"));
        assertEquals("OTRO", InfoEntorno.clasificarSistemaOperativo(null));
    }

    @Test
    @DisplayName("Calcula porcentaje de memoria usada")
    void memoriaUsada() {
        assertEquals(75, InfoEntorno.porcentajeMemoriaUsada(250, 1000));
        assertEquals(0, InfoEntorno.porcentajeMemoriaUsada(1000, 1000));
        assertEquals(100, InfoEntorno.porcentajeMemoriaUsada(0, 1000));
    }

    @Test
    @DisplayName("Evita overflow con valores grandes de bytes")
    void valoresGrandes() {
        long total = 4_000_000_000L;
        long libres = 1_000_000_000L;
        assertEquals(75, InfoEntorno.porcentajeMemoriaUsada(libres, total));
    }

    @Test
    @DisplayName("Rechaza valores de memoria inválidos")
    void memoriaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> InfoEntorno.porcentajeMemoriaUsada(10, 0));
        assertThrows(IllegalArgumentException.class, () -> InfoEntorno.porcentajeMemoriaUsada(-1, 100));
        assertThrows(IllegalArgumentException.class, () -> InfoEntorno.porcentajeMemoriaUsada(101, 100));
    }
}
