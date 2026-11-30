package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CuentasLspTest {
    @Test
    @DisplayName("CajaAhorro y CuentaCorriente son sustituibles como CuentaOperable")
    void sustitucionOperable() {
        CuentaOperable ca = new CajaAhorro("Ana", 100.0);
        CuentaOperable cc = new CuentaCorriente("Luis", 50.0, 100.0);
        ProcesadorTransferencias pt = new ProcesadorTransferencias();

        assertFalse(pt.transferir(ca, cc, 150.0));
        assertTrue(pt.transferir(cc, ca, 120.0));
        assertEquals(220.0, ca.saldo(), 0.001);
        assertEquals(-70.0, cc.saldo(), 0.001);
    }

    @Test
    @DisplayName("Todas las cuentas son sustituibles como CuentaConsultable")
    void sustitucionConsultable() {
        List<CuentaConsultable> cuentas = List.of(
                new CajaAhorro("Ana", 100),
                new CuentaCorriente("Luis", 200, 50),
                new CuentaPlazoFijo("Sofia", 1000, 0.365)
        );
        double suma = cuentas.stream().mapToDouble(CuentaConsultable::saldo).sum();
        assertEquals(1300.0, suma, 0.001);
    }

    @Test
    @DisplayName("Plazo fijo calcula interés proporcional")
    void plazoFijoInteres() {
        CuentaPlazoFijo pf = new CuentaPlazoFijo("Sofia", 1000.0, 0.365);
        assertEquals(10.0, pf.calcularInteres(10), 0.001);
    }

    @Test
    @DisplayName("Rechaza montos no positivos en operaciones")
    void validaMontos() {
        CajaAhorro ca = new CajaAhorro("Ana", 100);
        assertThrows(IllegalArgumentException.class, () -> ca.depositar(0));
        assertThrows(IllegalArgumentException.class, () -> ca.extraer(-5));
    }
}
