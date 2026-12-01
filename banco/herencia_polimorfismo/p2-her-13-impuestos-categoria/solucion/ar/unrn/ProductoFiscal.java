package ar.unrn;

public class ProductoFiscal {
    private final String nombre;
    private final long precioBaseCentavos;
    private final CategoriaFiscal categoria;

    public ProductoFiscal(String nombre, long precioBaseCentavos, CategoriaFiscal categoria) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (precioBaseCentavos < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
        this.nombre = nombre.trim();
        this.precioBaseCentavos = precioBaseCentavos;
        this.categoria = categoria;
    }

    public long impuestoCentavos() {
        return categoria.calcularImpuestoCentavos(precioBaseCentavos);
    }

    public long precioFinalCentavos() {
        return precioBaseCentavos + impuestoCentavos();
    }
}
