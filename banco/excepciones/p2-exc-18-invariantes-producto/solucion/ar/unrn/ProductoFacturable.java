package ar.unrn;

public class ProductoFacturable {
    private final String codigo;
    private double precioBase;
    private int descuentoPorcentaje;
    private int stock;

    public ProductoFacturable(String codigo, double precioBase, int descuentoPorcentaje, int stock) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede ser nulo ni vacío");
        }
        validarPrecio(precioBase);
        validarDescuento(descuentoPorcentaje);
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.codigo = codigo.trim();
        this.precioBase = precioBase;
        this.descuentoPorcentaje = descuentoPorcentaje;
        this.stock = stock;
    }

    private void validarPrecio(double precio) {
        if (Double.isNaN(precio) || Double.isInfinite(precio) || precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
    }

    private void validarDescuento(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
    }

    public void cambiarPrecio(double nuevoPrecio) {
        validarPrecio(nuevoPrecio);
        this.precioBase = nuevoPrecio;
    }

    public void aplicarDescuento(int porcentaje) {
        validarDescuento(porcentaje);
        this.descuentoPorcentaje = porcentaje;
    }

    public void descontarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (cantidad > stock) {
            throw new IllegalStateException("Stock insuficiente");
        }
        this.stock -= cantidad;
    }

    public double precioFinal() {
        return precioBase * (1.0 - descuentoPorcentaje / 100.0);
    }

    public String codigo() {
        return codigo;
    }

    public double precioBase() {
        return precioBase;
    }

    public int descuentoPorcentaje() {
        return descuentoPorcentaje;
    }

    public int stock() {
        return stock;
    }
}
