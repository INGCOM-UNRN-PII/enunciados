package ar.unrn;

public class EjecutorSeguro {
    public static String ejecutarYCerrar(SesionRecurso sesion, String comando) {
        if (sesion == null) {
            throw new IllegalArgumentException("Sesión nula");
        }
        try (SesionRecurso s = sesion) {
            return s.ejecutar(comando);
        }
    }
}
