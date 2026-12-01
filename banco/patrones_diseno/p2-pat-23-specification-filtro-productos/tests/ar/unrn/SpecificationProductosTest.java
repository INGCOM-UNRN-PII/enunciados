package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SpecificationProductosTest {
    private final List<Producto> catalogo = List.of(
            new Producto("Mouse", "Perifericos", 20.0, 5),
            new Producto("Teclado", "Perifericos", 50.0, 0),
            new Producto("Monitor", "Pantallas", 300.0, 2),
            new Producto("Cable", "Accesorios", 10.0, 10)
    );

    @Test
    @DisplayName("Combina especificaciones con AND")
    void combinaAnd() {
        var buscador = new BuscadorProductos();
        var spec = new PorCategoria("Perifericos").and(new ConStockDisponible());
        var res = buscador.filtrar(catalogo, spec);
        assertEquals(1, res.size());
        assertEquals("Mouse", res.get(0).nombre());
    }

    @Test
    @DisplayName("Combina especificaciones con OR")
    void combinaOr() {
        var buscador = new BuscadorProductos();
        var spec = new PorCategoria("Pantallas").or(new PrecioMaximo(15.0));
        var res = buscador.filtrar(catalogo, spec);
        assertEquals(2, res.size());
    }

    @Test
    @DisplayName("Niega especificación con NOT")
    void niegaNot() {
        var buscador = new BuscadorProductos();
        var sinStock = new ConStockDisponible().not();
        var res = buscador.filtrar(catalogo, sinStock);
        assertEquals(1, res.size());
        assertEquals("Teclado", res.get(0).nombre());
    }

    @Test
    @DisplayName("Composición compleja (categoria AND precioMax) OR sinStock")
    void composicionCompleja() {
        var buscador = new BuscadorProductos();
        var spec = new PorCategoria("Accesorios").and(new PrecioMaximo(10.0)).or(new ConStockDisponible().not());
        var res = buscador.filtrar(catalogo, spec);
        assertEquals(2, res.size());
    }
}
