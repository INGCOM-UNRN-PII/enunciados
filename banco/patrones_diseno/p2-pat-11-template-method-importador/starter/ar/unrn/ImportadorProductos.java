package ar.unrn;
public class ImportadorProductos extends ImportadorDatos<ProductoImportado> {
    @Override protected boolean validarLinea(String linea) { throw new UnsupportedOperationException("Completar"); }
    @Override protected ProductoImportado parsearLinea(String linea) { throw new UnsupportedOperationException("Completar"); }
}
