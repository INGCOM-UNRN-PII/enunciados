package ar.unrn;
public class PlanBasico extends PlanSuscripcion {
    @Override public double precioMensual() { return 3000.0; }
    @Override public int pantallasSimultaneas() { return 1; }
    @Override public boolean incluye4K() { return false; }
}
