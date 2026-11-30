package ar.unrn;

public class CalculadoraArgs {
    public static int evaluar(String[] args) {
        if (args == null || args.length != 3 || args[0] == null || args[1] == null || args[2] == null) {
            throw new IllegalArgumentException("Se esperan 3 argumentos: <num1> <op> <num2>");
        }
        int a;
        int b;
        try {
            a = Integer.parseInt(args[0].trim());
            b = Integer.parseInt(args[2].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Operandos numéricos inválidos", e);
        }
        return switch (args[1].trim()) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new IllegalArgumentException("División por cero");
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Operador inválido: " + args[1]);
        };
    }
}
