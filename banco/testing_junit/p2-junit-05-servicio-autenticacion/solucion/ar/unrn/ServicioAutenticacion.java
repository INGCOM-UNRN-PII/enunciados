package ar.unrn;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class ServicioAutenticacion {
    private static final int MAX_INTENTOS = 3;
    private static final Duration DURACION_BLOQUEO = Duration.ofMinutes(15);

    private final RepositorioUsuarios repo;
    private final Reloj reloj;
    private final Map<String, Integer> intentosFallidos = new HashMap<>();
    private final Map<String, Instant> bloqueos = new HashMap<>();

    public ServicioAutenticacion(RepositorioUsuarios repo, Reloj reloj) {
        this.repo = Objects.requireNonNull(repo);
        this.reloj = Objects.requireNonNull(reloj);
    }

    public boolean autenticar(String usuario, String clave) {
        if (usuario == null || usuario.isBlank() || clave == null) {
            throw new IllegalArgumentException("Usuario y clave obligatorios");
        }
        Instant ahora = reloj.ahora();
        Instant hasta = bloqueos.get(usuario);
        if (hasta != null && ahora.isBefore(hasta)) {
            throw new UsuarioBloqueadoException("Usuario bloqueado hasta " + hasta);
        }

        Optional<String> esperada = repo.claveDe(usuario);
        if (esperada.isPresent() && esperada.get().equals(clave)) {
            intentosFallidos.remove(usuario);
            bloqueos.remove(usuario);
            return true;
        }

        int fallos = intentosFallidos.getOrDefault(usuario, 0) + 1;
        intentosFallidos.put(usuario, fallos);
        if (fallos >= MAX_INTENTOS) {
            bloqueos.put(usuario, ahora.plus(DURACION_BLOQUEO));
            intentosFallidos.remove(usuario);
        }
        return false;
    }
}
