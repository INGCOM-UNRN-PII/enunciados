package ar.unrn;

public class CategoriaLujo implements CategoriaFiscal {
    @Override
    public long calcularImpuestoCentavos(long precioBaseCentavos) {
        if (precioBaseCentavos < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        if (precioBaseCentavos == 0) {
            return 0;
        }
        return (precioBaseCentavos * 35) / 100 + 500;
    }
}
