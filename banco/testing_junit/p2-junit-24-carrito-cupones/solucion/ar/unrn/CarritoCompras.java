package ar.unrn;

public class CarritoCompras {
    private final RelojFecha reloj;
    private double subtotal;
    private Cupon cuponAplicado;

    public CarritoCompras(RelojFecha reloj) {
        if (reloj == null) {
            throw new IllegalArgumentException("El reloj no puede ser nulo");
        }
        this.reloj = reloj;
    }

    public void agregarItem(String nombre, double precioUnitario, int cantidad) {
        if (nombre == null || nombre.isBlank() || precioUnitario <= 0 || cantidad <= 0) {
            throw new IllegalArgumentException("Ítem inválido");
        }
        subtotal += precioUnitario * cantidad;
    }

    public void aplicarCupon(Cupon cupon) {
        if (cupon == null) {
            throw new IllegalArgumentException("El cupón no puede ser nulo");
        }
        if (reloj.hoy().isAfter(cupon.vencimiento())) {
            throw new IllegalStateException("Cupón vencido");
        }
        if (subtotal < cupon.montoMinimo()) {
            throw new IllegalStateException("Monto mínimo no alcanzado");
        }
        this.cuponAplicado = cupon;
    }

    public double subtotal() {
        return subtotal;
    }

    public double total() {
        if (cuponAplicado == null) {
            return subtotal;
        }
        return subtotal * (1.0 - cuponAplicado.porcentaje() / 100.0);
    }
}
