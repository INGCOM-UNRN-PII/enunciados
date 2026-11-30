package ar.unrn;

public class UsuarioInvalidoException extends Exception {
    private final String campo;

    public UsuarioInvalidoException(String campo, String mensaje) {
        super(mensaje);
        this.campo = campo;
    }

    public String campo() {
        return campo;
    }
}
