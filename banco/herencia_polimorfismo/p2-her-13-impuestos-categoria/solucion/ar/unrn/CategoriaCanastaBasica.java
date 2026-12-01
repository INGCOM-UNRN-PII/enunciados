package ar.unrn;

public class CategoriaCanastaBasica implements CategoriaFiscal {
    @Override
    public long calcularImpuestoCentavos(long precioBaseCentavos) {
        if (precioBaseCentavos < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        return (precioBaseCentavos * 10) / 100;
    }
}
