package ar.unrn;

public class CalculadorFactura {
    public double calcularTotal(double neto, CategoriaProducto categoria, MedioPago medioPago) {
        if (neto <= 0 || categoria == null || medioPago == null) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        double factorIva = switch (categoria) {
            case ALIMENTOS -> 1.105;
            case ELECTRONICA -> 1.21;
            case LIBROS -> 1.0;
        };
        double factorPago = switch (medioPago) {
            case EFECTIVO -> 0.95;
            case DEBITO -> 1.0;
            case CREDITO -> 1.10;
        };
        return neto * factorIva * factorPago;
    }
}
