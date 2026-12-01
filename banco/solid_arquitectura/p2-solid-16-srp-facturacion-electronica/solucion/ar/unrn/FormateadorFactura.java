package ar.unrn;

import java.util.Locale;

public class FormateadorFactura {
    public String formatear(String cuitCliente, TotalesFactura totales, String cae) {
        return "CUIT:" + cuitCliente + "|TOTAL:" + String.format(Locale.US, "%.2f", totales.totalFinal()) + "|CAE:" + cae;
    }
}
