package ar.unrn;
public class EnvioInternacional extends Envio {
    private final double arancelFijo;
    public EnvioInternacional(double pesoKg, double arancelFijo) {
        super(pesoKg);
        if (arancelFijo < 0) throw new IllegalArgumentException("Arancel no negativo");
        this.arancelFijo = arancelFijo;
    }
    @Override public double calcularCosto() { return 5000.0 + pesoKg * 800.0 + arancelFijo; }
    @Override public int diasEstimados() { return 7; }
}
