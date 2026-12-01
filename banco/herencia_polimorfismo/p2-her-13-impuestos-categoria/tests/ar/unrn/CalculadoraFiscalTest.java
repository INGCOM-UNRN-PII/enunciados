package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraFiscalTest {
    @Test
    @DisplayName("Calcula impuestos diferenciados por categoría")
    void impuestosPorCategoria() {
        ProductoFiscal libro = new ProductoFiscal("Libro", 10000, new CategoriaExenta());
        ProductoFiscal leche = new ProductoFiscal("Leche", 10000, new CategoriaCanastaBasica());
        ProductoFiscal silla = new ProductoFiscal("Silla", 10000, new CategoriaGeneral());
        ProductoFiscal reloj = new ProductoFiscal("Reloj", 10000, new CategoriaLujo());

        assertEquals(10000, libro.precioFinalCentavos());
        assertEquals(11000, leche.precioFinalCentavos());
        assertEquals(12100, silla.precioFinalCentavos());
        assertEquals(14000, reloj.precioFinalCentavos());
    }

    @Test
    @DisplayName("Suma total de impuestos de una lista heterogénea")
    void totalImpuestosLista() {
        List<ProductoFiscal> items = List.of(
                new ProductoFiscal("A", 1000, new CategoriaExenta()),
                new ProductoFiscal("B", 1000, new CategoriaGeneral()),
                new ProductoFiscal("C", 1000, new CategoriaCanastaBasica())
        );
        assertEquals(310, CalculadoraFiscal.totalImpuestos(items));
    }

    @Test
    @DisplayName("Categoría lujo con precio base cero retorna cero")
    void lujoPrecioCero() {
        assertEquals(0, new CategoriaLujo().calcularImpuestoCentavos(0));
    }

    @Test
    @DisplayName("Rechaza precios negativos o argumentos nulos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new CategoriaGeneral().calcularImpuestoCentavos(-1));
        assertThrows(IllegalArgumentException.class, () -> new ProductoFiscal("X", 100, null));
        assertThrows(IllegalArgumentException.class, () -> CalculadoraFiscal.totalImpuestos(null));
    }
}
