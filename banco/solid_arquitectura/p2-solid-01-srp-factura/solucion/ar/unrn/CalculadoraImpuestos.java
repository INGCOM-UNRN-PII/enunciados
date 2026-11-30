package ar.unrn;

public class CalculadoraImpuestos {
    private final double alicuotaIva;

    public CalculadoraImpuestos(double alicuotaIva) {
        if (alicuotaIva < 0 || alicuotaIva > 1.0) {
            throw new IllegalArgumentException("Alícuota fuera de rango");
        }
        this.alicuotaIva = alicuotaIva;
    }

    public double calcularIva(Factura factura) {
        if (factura == null) {
            throw new IllegalArgumentException("La factura no puede ser nula");
        }
        return factura.subtotalSinImpuestos() * alicuotaIva;
    }

    public double calcularTotal(Factura factura) {
        return factura.subtotalSinImpuestos() + calcularIva(factura);
    }
}
