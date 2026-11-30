package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SubastaObserverTest {
    @Test
    @DisplayName("Notifica a todos los observadores suscriptos ante una oferta superadora")
    void notificaSuscriptores() {
        Subasta s = new Subasta("Notebook", 100.0);
        PostorRegistrado p1 = new PostorRegistrado("Ana");
        PostorRegistrado p2 = new PostorRegistrado("Luis");
        s.suscribir(p1);
        s.suscribir(p2);

        s.ofertar("Ana", 150.0);
        assertEquals(List.of("Notebook:Ana:150.00"), p1.notificaciones());
        assertEquals(List.of("Notebook:Ana:150.00"), p2.notificaciones());
        assertEquals(150.0, s.mejorOferta().orElseThrow().monto(), 0.001);
    }

    @Test
    @DisplayName("Un observador desuscripto deja de recibir notificaciones")
    void desuscribir() {
        Subasta s = new Subasta("Libro", 50.0);
        PostorRegistrado p1 = new PostorRegistrado("Ana");
        s.suscribir(p1);
        s.ofertar("Bob", 60.0);
        s.desuscribir(p1);
        s.ofertar("Bob", 80.0);
        assertEquals(1, p1.notificaciones().size());
    }

    @Test
    @DisplayName("Rechaza ofertas menores o iguales al monto actual")
    void rechazaOfertaBaja() {
        Subasta s = new Subasta("Silla", 100.0);
        assertThrows(IllegalArgumentException.class, () -> s.ofertar("Ana", 100.0));
        s.ofertar("Ana", 120.0);
        assertThrows(IllegalArgumentException.class, () -> s.ofertar("Luis", 110.0));
    }

    @Test
    @DisplayName("No duplica suscripciones del mismo observador")
    void sinDuplicados() {
        Subasta s = new Subasta("Mesa", 10.0);
        PostorRegistrado p = new PostorRegistrado("Ana");
        s.suscribir(p);
        s.suscribir(p);
        s.ofertar("Ana", 20.0);
        assertEquals(1, p.notificaciones().size());
    }
}
