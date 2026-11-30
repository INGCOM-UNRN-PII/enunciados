package ar.unrn;

public class ValidadorUsuario {
    public void validar(String email, String passwordPlana, String nombre) {
        if (email == null || email.isBlank() || email.contains(" ")) {
            throw new IllegalArgumentException("Email inválido");
        }
        int arroba = email.indexOf('@');
        if (arroba <= 0 || email.indexOf('.', arroba) <= arroba + 1) {
            throw new IllegalArgumentException("Formato de email inválido");
        }
        if (passwordPlana == null || passwordPlana.length() < 8) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
    }
}
