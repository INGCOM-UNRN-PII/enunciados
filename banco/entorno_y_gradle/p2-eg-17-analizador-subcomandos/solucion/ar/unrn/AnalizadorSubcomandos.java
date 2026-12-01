package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AnalizadorSubcomandos {
    private static final Set<String> VALIDOS = Set.of("build", "test", "run");

    public static ComandoCli analizar(String[] args) {
        if (args == null || args.length == 0 || args[0] == null || !VALIDOS.contains(args[0])) {
            throw new IllegalArgumentException("Subcomando inválido o faltante");
        }
        String subcomando = args[0];
        boolean verbose = false;
        String perfil = "default";
        List<String> objetivos = new ArrayList<>();

        for (int i = 1; i < args.length; i++) {
            String arg = args[i];
            if (arg == null || arg.isBlank()) {
                throw new IllegalArgumentException("Argumento vacío");
            }
            if (arg.equals("--verbose") || arg.equals("-v")) {
                verbose = true;
            } else if (arg.startsWith("--profile=")) {
                String valor = arg.substring("--profile=".length());
                if (valor.isBlank()) {
                    throw new IllegalArgumentException("Perfil vacío");
                }
                perfil = valor;
            } else if (arg.startsWith("-")) {
                throw new IllegalArgumentException("Flag desconocido: " + arg);
            } else {
                objetivos.add(arg);
            }
        }
        return new ComandoCli(subcomando, verbose, perfil, objetivos);
    }
}
