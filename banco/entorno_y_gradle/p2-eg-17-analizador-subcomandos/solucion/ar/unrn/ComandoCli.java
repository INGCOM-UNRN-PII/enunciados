package ar.unrn;

import java.util.List;

public record ComandoCli(String subcomando, boolean verbose, String perfil, List<String> objetivos) {
    public ComandoCli {
        objetivos = List.copyOf(objetivos);
    }
}
