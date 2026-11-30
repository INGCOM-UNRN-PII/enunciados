package ar.unrn;

public class MotorDescuentos {
    private static final double TOPE_DESCUENTO = 15000.0;

    public double calcularTotalConDescuento(double subtotal, String codigoCupon) {
        if (subtotal < 0) {
            throw new IllegalArgumentException("El subtotal no puede ser negativo");
        }
        double factorVolumen = 1.0;
        if (subtotal >= 50000.0) {
            factorVolumen = 0.85;
        } else if (subtotal >= 20000.0) {
            factorVolumen = 0.90;
        }
        double trasVolumen = subtotal * factorVolumen;

        double trasCupon = trasVolumen;
        if (codigoCupon != null && !codigoCupon.isBlank()) {
            if (!"BIENVENIDA10".equals(codigoCupon)) {
                throw new IllegalArgumentException("Cupón inválido: " + codigoCupon);
            }
            trasCupon = trasVolumen * 0.90;
        }

        double descuentoTotal = subtotal - trasCupon;
        if (descuentoTotal > TOPE_DESCUENTO) {
            trasCupon = subtotal - TOPE_DESCUENTO;
        }
        return Math.round(trasCupon * 100.0) / 100.0;
    }
}
