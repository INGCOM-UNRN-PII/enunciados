package ar.unrn.arreglos.dinamico;

import ar.unrn.arreglos.basico.ArregloGenerico;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests para ArregloDinámico")
public class ArregloDinamicoTest {

    @Test
    @DisplayName("insertar incrementa el tamaño y desplaza elementos")
    void testInsertar() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>(2);
        arreglo.modificar(0, 10);
        arreglo.modificar(1, 20);
        
        arreglo.insertar(15, 1); // Insertar en el medio
        
        assertEquals(3, arreglo.largo());
        assertEquals(10, arreglo.obtener(0));
        assertEquals(15, arreglo.obtener(1));
        assertEquals(20, arreglo.obtener(2));
    }

    @Test
    @DisplayName("insertar al principio")
    void testInsertarInicio() {
        ArregloDinamico<String> arreglo = new ArregloDinamico<>(1);
        arreglo.modificar(0, "Mundo");
        arreglo.insertar("Hola", 0);
        
        assertEquals(2, arreglo.largo());
        assertEquals("Hola", arreglo.obtener(0));
        assertEquals("Mundo", arreglo.obtener(1));
    }

    @Test
    @DisplayName("insertar al final")
    void testInsertarFinal() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>(1);
        arreglo.modificar(0, 1);
        arreglo.insertar(2, 1);
        
        assertEquals(2, arreglo.largo());
        assertEquals(1, arreglo.obtener(0));
        assertEquals(2, arreglo.obtener(1));
    }

    @Test
    @DisplayName("borrar disminuye el tamaño y desplaza elementos")
    void testBorrar() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>(3);
        arreglo.modificar(0, 1);
        arreglo.modificar(1, 2);
        arreglo.modificar(2, 3);
        
        arreglo.borrar(1); // Borrar el 2
        
        assertEquals(2, arreglo.largo());
        assertEquals(1, arreglo.obtener(0));
        assertEquals(3, arreglo.obtener(1));
    }

    @Test
    @DisplayName("borrar el primer elemento")
    void testBorrarInicio() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>(2);
        arreglo.modificar(0, 1);
        arreglo.modificar(1, 2);
        
        arreglo.borrar(0);
        
        assertEquals(1, arreglo.largo());
        assertEquals(2, arreglo.obtener(0));
    }

    @Test
    @DisplayName("borrar el último elemento")
    void testBorrarFinal() {
        ArregloDinamico<Integer> arreglo = new ArregloDinamico<>(2);
        arreglo.modificar(0, 1);
        arreglo.modificar(1, 2);
        
        arreglo.borrar(1);
        
        assertEquals(1, arreglo.largo());
        assertEquals(1, arreglo.obtener(0));
    }
}
