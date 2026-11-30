package ar.unrn;

import java.util.Locale;

public class FormateadorFactura {
    public String formatearTexto(Factura factura, CalculadoraImpuestos calculadora) {
        if (factura == null || calculadora == null) {
            throw new IllegalArgumentException("Factura y calculadora son obligatorios");
        }
        double sub = factura.subtotalSinImpuestos();
        double iva = calculadora.calcularIva(factura);
        double tot = calculadora.calcularTotal(factura);
        return String.format(
                Locale.US,
                "Factura %s | Cliente: %s | Subtotal: %.2f | IVA: %.2f | Total: %.2f",
                factura.numero(), factura.cliente(), sub, iva, tot
        );
    }
}
