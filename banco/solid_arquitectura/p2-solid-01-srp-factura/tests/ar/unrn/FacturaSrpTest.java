package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class FacturaSrpTest {
    @Test
    @DisplayName("Calcula subtotal, IVA y total correctamente")
    void calculaTotales() {
        Factura f = new Factura("A-001", "Ana Perez", List.of(
                new ItemFactura("Teclado", 2, 100.0),
                new ItemFactura("Mouse", 1, 50.0)
        ));
        CalculadoraImpuestos calc = new CalculadoraImpuestos(0.21);
        assertEquals(250.0, f.subtotalSinImpuestos(), 0.001);
        assertEquals(52.5, calc.calcularIva(f), 0.001);
        assertEquals(302.5, calc.calcularTotal(f), 0.001);
    }

    @Test
    @DisplayName("Formatea la factura en texto con dos decimales")
    void formateaTexto() {
        Factura f = new Factura("B-002", "Luis", List.of(new ItemFactura("Monitor", 1, 1000.0)));
        CalculadoraImpuestos calc = new CalculadoraImpuestos(0.10);
        FormateadorFactura fmt = new FormateadorFactura();
        String texto = fmt.formatearTexto(f, calc);
        assertEquals("Factura B-002 | Cliente: Luis | Subtotal: 1000.00 | IVA: 100.00 | Total: 1100.00", texto);
    }

    @Test
    @DisplayName("Guarda y busca facturas en memoria evitando duplicados")
    void repositorioMemoria() {
        RepositorioFacturas repo = new RepositorioFacturasMemoria();
        Factura f = new Factura("A-001", "Ana", List.of(new ItemFactura("Cable", 1, 10.0)));
        repo.guardar(f);
        assertTrue(repo.buscarPorNumero("A-001").isPresent());
        assertEquals(1, repo.listarTodas().size());
        assertThrows(IllegalStateException.class, () -> repo.guardar(f));
    }

    @Test
    @DisplayName("Valida precondiciones de ítems, factura y alícuota")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ItemFactura("", 1, 10.0));
        assertThrows(IllegalArgumentException.class, () -> new ItemFactura("X", 0, 10.0));
        assertThrows(IllegalArgumentException.class, () -> new Factura("1", "Cliente", List.of()));
        assertThrows(IllegalArgumentException.class, () -> new CalculadoraImpuestos(1.5));
    }
}
