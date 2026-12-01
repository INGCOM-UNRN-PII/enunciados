package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class InventarioServiceTest {

    @Test
    @DisplayName("Ingresa stock y transfiere atómicamente entre depósitos")
    void ingresoYTransferencia() {
        InventarioService inv = new InventarioService();
        inv.ingresar("NORTE", "SKU-1", 10);
        inv.transferir("NORTE", "SUR", "SKU-1", 4);
        assertEquals(6, inv.stockEn("NORTE", "SKU-1"));
        assertEquals(4, inv.stockEn("SUR", "SKU-1"));
        assertEquals(10, inv.stockTotal("SKU-1"));
    }

    @Test
    @DisplayName("Transferencia con stock insuficiente falla sin alterar inventario")
    void transferenciaFallida() {
        InventarioService inv = new InventarioService();
        inv.ingresar("NORTE", "SKU-2", 3);
        assertThrows(StockInsuficienteException.class, () -> inv.transferir("NORTE", "SUR", "SKU-2", 5));
        assertEquals(3, inv.stockEn("NORTE", "SKU-2"));
        assertEquals(0, inv.stockEn("SUR", "SKU-2"));
    }

    @Test
    @DisplayName("Detecta SKUs bajo umbral y genera reporte ordenado en archivo")
    void bajoStockYReporte(@TempDir Path tempDir) throws IOException {
        InventarioService inv = new InventarioService();
        inv.ingresar("D1", "SKU-B", 2);
        inv.ingresar("D1", "SKU-A", 15);
        assertEquals(List.of("SKU-B"), inv.skusBajoStock(5));

        Path rep = tempDir.resolve("reporte.txt");
        inv.generarReporte(rep);
        assertEquals(List.of("SKU-A=15", "SKU-B=2"), Files.readAllLines(rep));
    }

    @Test
    @DisplayName("Valida parámetros de ingreso y transferencia")
    void validaciones() {
        InventarioService inv = new InventarioService();
        assertThrows(IllegalArgumentException.class, () -> inv.ingresar("", "SKU", 1));
        assertThrows(IllegalArgumentException.class, () -> inv.transferir("D1", "D1", "SKU", 1));
    }
}
