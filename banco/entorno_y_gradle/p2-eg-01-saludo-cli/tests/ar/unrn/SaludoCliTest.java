package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SaludoCliTest {
    @Test
    @DisplayName("Saluda con el primer argumento sin espacios extra")
    void saludoConNombre() {
        assertEquals("Hola, Ana!", SaludoCli.formatearSaludo(new String[]{"  Ana  ", "Extra"}));
    }

    @Test
    @DisplayName("Arreglo vacío retorna saludo por defecto")
    void arregloVacio() {
        assertEquals("Hola, mundo!", SaludoCli.formatearSaludo(new String[]{}));
    }

    @Test
    @DisplayName("Arreglo null retorna saludo por defecto")
    void arregloNull() {
        assertEquals("Hola, mundo!", SaludoCli.formatearSaludo(null));
    }

    @Test
    @DisplayName("Primer elemento en blanco retorna saludo por defecto")
    void primerElementoEnBlanco() {
        assertEquals("Hola, mundo!", SaludoCli.formatearSaludo(new String[]{"   "}));
    }
}
