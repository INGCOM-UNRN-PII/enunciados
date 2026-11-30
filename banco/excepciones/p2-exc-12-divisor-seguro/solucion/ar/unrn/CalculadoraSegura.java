package ar.unrn;

public class CalculadoraSegura {
    public static int dividir(int dividendo, int divisor) throws DivisionPorCeroException {
        if (divisor == 0) {
            throw new DivisionPorCeroException("No se puede dividir por cero");
        }
        return dividendo / divisor;
    }

    public static int[] dividirTodos(int[] numeradores, int divisor) throws DivisionPorCeroException {
        if (numeradores == null) {
            throw new IllegalArgumentException("Arreglo nulo");
        }
        if (divisor == 0) {
            throw new DivisionPorCeroException("No se puede dividir por cero");
        }
        int[] resultado = new int[numeradores.length];
        for (int i = 0; i < numeradores.length; i++) {
            resultado[i] = numeradores[i] / divisor;
        }
        return resultado;
    }
}
