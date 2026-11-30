package ar.unrn;

public class Usuario {
    private final String email;
    private final String passwordHash;
    private final String nombre;

    public Usuario(String email, String passwordHash, String nombre) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.nombre = nombre;
    }

    public String email() { return email; }
    public String passwordHash() { return passwordHash; }
    public String nombre() { return nombre; }
}
