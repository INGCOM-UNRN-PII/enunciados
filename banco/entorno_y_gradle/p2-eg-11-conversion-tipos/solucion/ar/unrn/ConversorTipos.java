package ar.unrn;

public class ConversorTipos {
    public static int aEnteroSeguro(long valor) {
        if (valor < Integer.MIN_VALUE || valor > Integer.MAX_VALUE) {
            throw new ArithmeticException("Overflow al convertir a int: " + valor);
        }
        return (int) valor;
    }

    public static double porcentaje(int parte, int total) {
        if (total <= 0 || parte < 0 || parte > total) {
            throw new IllegalArgumentException("Valores inválidos para porcentaje");
        }
        double raw = (parte * 100.0) / total;
        return Math.round(raw * 100.0) / 100.0;
    }
}
