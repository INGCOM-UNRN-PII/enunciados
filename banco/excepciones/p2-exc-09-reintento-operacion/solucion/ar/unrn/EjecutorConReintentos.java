package ar.unrn;

public class EjecutorConReintentos {
    public static <T> T ejecutar(OperacionFallible<T> operacion, int maxIntentos)
            throws ReintentosAgotadosException {
        if (operacion == null || maxIntentos <= 0) {
            throw new IllegalArgumentException("Operación nula o intentos inválidos");
        }
        Exception ultima = null;
        for (int intento = 1; intento <= maxIntentos; intento++) {
            try {
                return operacion.ejecutar();
            } catch (Exception e) {
                ultima = e;
            }
        }
        throw new ReintentosAgotadosException(maxIntentos, ultima);
    }
}
