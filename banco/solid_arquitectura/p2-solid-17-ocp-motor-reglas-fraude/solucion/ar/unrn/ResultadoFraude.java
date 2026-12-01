package ar.unrn;

import java.util.List;

public record ResultadoFraude(int puntajeTotal, boolean bloqueada, List<String> reglasDisparadas) {
}
