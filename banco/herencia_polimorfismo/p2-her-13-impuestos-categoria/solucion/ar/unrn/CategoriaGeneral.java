package ar.unrn;

public class CategoriaGeneral implements CategoriaFiscal {
    @Override
    public long calcularImpuestoCentavos(long precioBaseCentavos) {
        if (precioBaseCentavos < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        return (precioBaseCentavos * 21) / 100;
    }
}
