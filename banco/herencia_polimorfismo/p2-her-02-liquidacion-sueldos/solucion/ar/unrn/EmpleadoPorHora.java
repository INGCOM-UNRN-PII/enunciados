package ar.unrn;

public class EmpleadoPorHora extends Empleado {
    private final double valorHora;
    private final int horasTrabajadas;

    public EmpleadoPorHora(String legajo, String nombre, double valorHora, int horasTrabajadas) {
        super(legajo, nombre);
        if (valorHora <= 0 || horasTrabajadas < 0) throw new IllegalArgumentException("Datos inválidos");
        this.valorHora = valorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
        return valorHora * horasTrabajadas;
    }
}
