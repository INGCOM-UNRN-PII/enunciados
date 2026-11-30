package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class ProxyDocumentosTest {
    @Test
    @DisplayName("Cachea lecturas repetidas evitando invocar al almacén real")
    void cacheaLecturas() {
        AlmacenDocumentosReal real = new AlmacenDocumentosReal(Map.of("doc1", "Secreto"));
        AlmacenDocumentos proxy = new ProxyAlmacenDocumentos(real, "LECTOR");

        assertEquals("Secreto", proxy.obtenerContenido("doc1"));
        assertEquals("Secreto", proxy.obtenerContenido("doc1"));
        assertEquals(1, real.cantidadLecturasReales());
    }

    @Test
    @DisplayName("Deniega acceso a roles no autorizados sin tocar el almacén real")
    void deniegaAcceso() {
        AlmacenDocumentosReal real = new AlmacenDocumentosReal(Map.of("doc1", "Secreto"));
        AlmacenDocumentos proxy = new ProxyAlmacenDocumentos(real, "INVITADO");

        assertThrows(SecurityException.class, () -> proxy.obtenerContenido("doc1"));
        assertEquals(0, real.cantidadLecturasReales());
    }

    @Test
    @DisplayName("Rol ADMIN tiene acceso permitido")
    void rolAdmin() {
        AlmacenDocumentosReal real = new AlmacenDocumentosReal(Map.of("doc2", "Info"));
        AlmacenDocumentos proxy = new ProxyAlmacenDocumentos(real, "admin");
        assertEquals("Info", proxy.obtenerContenido("doc2"));
    }

    @Test
    @DisplayName("Propaga excepción si el documento no existe")
    void documentoInexistente() {
        AlmacenDocumentosReal real = new AlmacenDocumentosReal(Map.of());
        AlmacenDocumentos proxy = new ProxyAlmacenDocumentos(real, "ADMIN");
        assertThrows(IllegalArgumentException.class, () -> proxy.obtenerContenido("x"));
    }
}
