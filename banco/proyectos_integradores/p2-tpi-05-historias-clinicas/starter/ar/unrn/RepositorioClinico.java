package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class RepositorioClinico {

    public void registrarConsulta(String dniPaciente, ConsultaMedica consulta) {
        throw new UnsupportedOperationException("Completar");
    }

    public List<ConsultaMedica> historialDe(String dniPaciente) {
        throw new UnsupportedOperationException("Completar");
    }

    public void guardarEnArchivo(Path archivo) throws IOException {
        throw new UnsupportedOperationException("Completar");
    }

    public static RepositorioClinico cargarDesdeArchivo(Path archivo) throws IOException {
        throw new UnsupportedOperationException("Completar");
    }
}
