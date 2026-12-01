package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VisitorAstTest {
    @Test
    @DisplayName("Evalúa expresión compuesta (2 + 3) * 4")
    void evaluaExpresion() {
        Expresion expr = new Multiplicacion(new Suma(new Numero(2), new Numero(3)), new Numero(4));
        assertEquals(20, expr.aceptar(new EvaluadorVisitor()));
    }

    @Test
    @DisplayName("Formatea expresión en notación infija")
    void formateaExpresion() {
        Expresion expr = new Multiplicacion(new Suma(new Numero(2), new Numero(3)), new Numero(4));
        assertEquals("((2 + 3) * 4)", expr.aceptar(new FormateadorInfijoVisitor()));
    }

    @Test
    @DisplayName("Evalúa nodo hoja Numero")
    void evaluaHoja() {
        Expresion n = new Numero(-7);
        assertEquals(-7, n.aceptar(new EvaluadorVisitor()));
        assertEquals("-7", n.aceptar(new FormateadorInfijoVisitor()));
    }

    @Test
    @DisplayName("Permite agregar un nuevo visitante sin tocar los nodos")
    void nuevoVisitante() {
        Expresion expr = new Suma(new Numero(1), new Multiplicacion(new Numero(2), new Numero(3)));
        int hojas = expr.aceptar(new VisitanteExpresion<Integer>() {
            @Override public Integer visitarNumero(Numero n) { return 1; }
            @Override public Integer visitarSuma(Suma s) { return s.izquierda().aceptar(this) + s.derecha().aceptar(this); }
            @Override public Integer visitarMultiplicacion(Multiplicacion m) { return m.izquierda().aceptar(this) + m.derecha().aceptar(this); }
        });
        assertEquals(3, hojas);
    }
}
