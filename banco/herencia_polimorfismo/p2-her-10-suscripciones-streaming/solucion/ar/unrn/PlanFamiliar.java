package ar.unrn;
public class PlanFamiliar extends PlanSuscripcion {
    private final int perfilesExtra;
    public PlanFamiliar(int perfilesExtra) {
        if (perfilesExtra < 0 || perfilesExtra > 3) {
            throw new IllegalArgumentException("Perfiles extra debe estar entre 0 y 3");
        }
        this.perfilesExtra = perfilesExtra;
    }
    @Override public double precioMensual() { return 8000.0 + perfilesExtra * 1000.0; }
    @Override public int pantallasSimultaneas() { return 4 + perfilesExtra; }
    @Override public boolean incluye4K() { return true; }
}
