package ar.unrn;
public class PlanEstandar extends PlanSuscripcion {
    @Override public double precioMensual() { return 5500.0; }
    @Override public int pantallasSimultaneas() { return 2; }
    @Override public boolean incluye4K() { return false; }
}
