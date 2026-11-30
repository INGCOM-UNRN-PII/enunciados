package ar.unrn;

public class ValidadorUsuario {
    public static void validarNombre(String nombre) throws UsuarioInvalidoException {
        if (nombre == null || nombre.trim().length() < 3) {
            throw new UsuarioInvalidoException("nombre", "El nombre debe tener al menos 3 caracteres");
        }
    }

    public static void validarEdad(int edad) throws UsuarioInvalidoException {
        if (edad < 18 || edad > 120) {
            throw new UsuarioInvalidoException("edad", "La edad debe estar entre 18 y 120");
        }
    }

    public static void validarEmail(String email) throws UsuarioInvalidoException {
        if (email == null) {
            throw new UsuarioInvalidoException("email", "Email nulo");
        }
        String e = email.trim();
        int arroba = e.indexOf('@');
        if (arroba <= 0 || arroba != e.lastIndexOf('@')) {
            throw new UsuarioInvalidoException("email", "Email sin arroba válida");
        }
        String dominio = e.substring(arroba + 1);
        int punto = dominio.indexOf('.');
        if (punto <= 0 || punto == dominio.length() - 1) {
            throw new UsuarioInvalidoException("email", "Dominio de email inválido");
        }
    }

    public static void registrar(String nombre, int edad, String email) throws UsuarioInvalidoException {
        validarNombre(nombre);
        validarEdad(edad);
        validarEmail(email);
    }
}
