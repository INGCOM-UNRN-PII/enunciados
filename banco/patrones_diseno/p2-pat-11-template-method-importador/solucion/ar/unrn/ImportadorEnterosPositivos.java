package ar.unrn;

public class ImportadorEnterosPositivos extends ImportadorDatos<Integer> {
    @Override
    protected boolean validarLinea(String linea) {
        try {
            return Integer.parseInt(linea.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    protected Integer parsearLinea(String linea) {
        return Integer.parseInt(linea.trim());
    }
}
