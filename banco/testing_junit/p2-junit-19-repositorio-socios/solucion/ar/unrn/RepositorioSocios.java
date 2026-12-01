package ar.unrn;

import java.util.Optional;

public interface RepositorioSocios {
    Optional<Socio> buscarPorDni(String dni);

    void guardar(Socio socio);
}
