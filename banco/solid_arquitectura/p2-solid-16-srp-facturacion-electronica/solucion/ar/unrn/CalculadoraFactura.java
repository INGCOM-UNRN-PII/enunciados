package ar.unrn;

import java.util.List;

public class CalculadoraFactura {
    public TotalesFactura calcular(List<ItemFactura> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("La factura debe tener al menos un ítem");
        }
        double neto = 0.0;
        double iva = 0.0;
        for (ItemFactura item : items) {
            double sub = item.cantidad() * item.precioUnitario();
            neto += sub;
            iva += sub * item.alicuotaIva();
        }
        return new TotalesFactura(neto, iva, neto + iva);
    }
}
