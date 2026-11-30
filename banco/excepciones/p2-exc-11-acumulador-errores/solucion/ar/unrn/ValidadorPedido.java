package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ValidadorPedido {
    public static void validar(String cliente, int cantidadItems, double total)
            throws ValidacionMultipleException {
        List<String> errores = new ArrayList<>();
        if (cliente == null || cliente.isBlank()) {
            errores.add("Cliente obligatorio");
        }
        if (cantidadItems <= 0) {
            errores.add("Cantidad debe ser positiva");
        }
        if (total < 0) {
            errores.add("Total no puede ser negativo");
        }
        if (!errores.isEmpty()) {
            throw new ValidacionMultipleException(errores);
        }
    }
}
