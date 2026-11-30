package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrdenCompraTest {

    @Test
    @DisplayName("Mutar la lista original luego de construir la orden no afecta a la orden")
    void copiaDefensivaEnConstructor() {
        List<ItemOrden> lista = new ArrayList<>();
        lista.add(new ItemOrden("Cuaderno", 2, 1500));
        OrdenCompra orden = new OrdenCompra(lista);

        lista.add(new ItemOrden("Lapicera", 5, 300));
        assertEquals(1, orden.items().size());
        assertEquals(3000, orden.totalCentavos());
    }

    @Test
    @DisplayName("La lista devuelta por items() es inmodificable")
    void listaDevueltaInmodificable() {
        OrdenCompra orden = new OrdenCompra(List.of(new ItemOrden("Libro", 1, 5000)));
        assertThrows(UnsupportedOperationException.class,
            () -> orden.items().add(new ItemOrden("Otro", 1, 100)));
    }

    @Test
    @DisplayName("Rechaza lista vacía o nula")
    void rechazaVaciaONula() {
        assertThrows(IllegalArgumentException.class, () -> new OrdenCompra(List.of()));
        assertThrows(IllegalArgumentException.class, () -> new OrdenCompra(null));
    }

    @Test
    @DisplayName("Calcula correctamente el total de múltiples ítems")
    void calculaTotal() {
        OrdenCompra orden = new OrdenCompra(List.of(
            new ItemOrden("A", 2, 1000),
            new ItemOrden("B", 3, 500)
        ));
        assertEquals(3500, orden.totalCentavos());
    }
}
