package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BebidasDecoratorTest {
    @Test
    @DisplayName("Apila múltiples decoradores sobre CafeSimple")
    void cafeConAgregados() {
        Bebida b = new ConCrema(new ConChocolate(new ConLeche(new CafeSimple())));
        assertEquals("Café simple, con leche, con chocolate, con crema", b.descripcion());
        assertEquals(400.0, b.costo(), 0.001);
    }

    @Test
    @DisplayName("Permite repetir el mismo agregado (doble leche)")
    void dobleLeche() {
        Bebida b = new ConLeche(new ConLeche(new TeVerde()));
        assertEquals("Té verde, con leche, con leche", b.descripcion());
        assertEquals(250.0, b.costo(), 0.001);
    }

    @Test
    @DisplayName("Bebida base sin decoradores conserva su precio")
    void baseSola() {
        assertEquals(200.0, new CafeSimple().costo(), 0.001);
        assertEquals(150.0, new TeVerde().costo(), 0.001);
    }

    @Test
    @DisplayName("Rechaza bebida base nula en decoradores")
    void rechazaNulo() {
        assertThrows(NullPointerException.class, () -> new ConLeche(null));
    }
}
