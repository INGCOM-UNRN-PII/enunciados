package ar.unrn;

public class Socio {
    private final String dni;
    private final String nombre;
    private final boolean activo;

    public Socio(String dni, String nombre, boolean activo) {
        this.dni = dni;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String dni() {
        return dni;
    }

    public String nombre() {
        return nombre;
    }

    public boolean activo() {
        return activo;
    }
}
