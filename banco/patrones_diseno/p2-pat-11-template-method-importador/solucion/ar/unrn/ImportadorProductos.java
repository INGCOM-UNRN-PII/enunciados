package ar.unrn;

public class ImportadorProductos extends ImportadorDatos<ProductoImportado> {
    @Override
    protected boolean validarLinea(String linea) {
        String[] partes = linea.split(";", -1);
        if (partes.length != 2 || partes[0].isBlank()) return false;
        try {
            return Double.parseDouble(partes[1].trim()) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    protected ProductoImportado parsearLinea(String linea) {
        String[] partes = linea.split(";", 2);
        return new ProductoImportado(partes[0].trim(), Double.parseDouble(partes[1].trim()));
    }
}
