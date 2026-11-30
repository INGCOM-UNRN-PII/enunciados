package ar.unrn;

import java.util.Optional;

public interface RepositorioUsuarios {
    boolean existeEmail(String email);
    void guardar(Usuario usuario);
    Optional<Usuario> buscarPorEmail(String email);
}
