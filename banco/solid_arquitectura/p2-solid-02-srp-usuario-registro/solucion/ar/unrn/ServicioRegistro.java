package ar.unrn;

import java.util.Objects;

public class ServicioRegistro {
    private final ValidadorUsuario validador;
    private final CodificadorPassword codificador;
    private final RepositorioUsuarios repositorio;
    private final NotificadorBienvenida notificador;

    public ServicioRegistro(ValidadorUsuario validador, CodificadorPassword codificador,
                            RepositorioUsuarios repositorio, NotificadorBienvenida notificador) {
        this.validador = Objects.requireNonNull(validador);
        this.codificador = Objects.requireNonNull(codificador);
        this.repositorio = Objects.requireNonNull(repositorio);
        this.notificador = Objects.requireNonNull(notificador);
    }

    public Usuario registrar(String email, String passwordPlana, String nombre) {
        validador.validar(email, passwordPlana, nombre);
        String emailNormalizado = email.trim().toLowerCase();
        if (repositorio.existeEmail(emailNormalizado)) {
            throw new IllegalStateException("El email ya está registrado");
        }
        String hash = codificador.codificar(passwordPlana);
        Usuario usuario = new Usuario(emailNormalizado, hash, nombre.trim());
        repositorio.guardar(usuario);
        notificador.enviarBienvenida(usuario);
        return usuario;
    }
}
