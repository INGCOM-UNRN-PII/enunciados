package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompositeArchivosTest {
    @Test
    @DisplayName("Calcula tamaño y cantidad de archivos recursivamente")
    void arbolRecursivo() {
        Carpeta raiz = new Carpeta("raiz");
        Carpeta docs = new Carpeta("docs");
        docs.agregar(new Archivo("cv.pdf", 1200));
        docs.agregar(new Archivo("foto.png", 800));
        raiz.agregar(docs);
        raiz.agregar(new Archivo("readme.md", 100));

        assertEquals(2100, raiz.tamanioBytes());
        assertEquals(3, raiz.cantidadArchivos());
    }

    @Test
    @DisplayName("Carpeta vacía tiene tamaño 0 y 0 archivos")
    void carpetaVacia() {
        Carpeta vacia = new Carpeta("vacia");
        assertEquals(0, vacia.tamanioBytes());
        assertEquals(0, vacia.cantidadArchivos());
    }

    @Test
    @DisplayName("No permite agregarse a sí misma ni elementos nulos")
    void evitaAutoReferencia() {
        Carpeta c = new Carpeta("c");
        assertThrows(IllegalArgumentException.class, () -> c.agregar(c));
        assertThrows(IllegalArgumentException.class, () -> c.agregar(null));
    }

    @Test
    @DisplayName("Valida nombre y tamaño negativo en Archivo")
    void validaArchivo() {
        assertThrows(IllegalArgumentException.class, () -> new Archivo("", 10));
        assertThrows(IllegalArgumentException.class, () -> new Archivo("a.txt", -1));
    }
}
