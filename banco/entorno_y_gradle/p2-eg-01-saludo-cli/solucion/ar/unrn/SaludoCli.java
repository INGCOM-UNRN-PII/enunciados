package ar.unrn;

public class SaludoCli {
    public static String formatearSaludo(String[] args) {
        if (args == null || args.length == 0 || args[0] == null || args[0].isBlank()) {
            return "Hola, mundo!";
        }
        return "Hola, " + args[0].trim() + "!";
    }

    public static void main(String[] args) {
        System.out.println(formatearSaludo(args));
    }
}
