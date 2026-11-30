package ar.unrn;

import java.util.Optional;

public interface RepositorioUsuarios {
    Optional<String> claveDe(String usuario);
}
