package ar.unrn;

public class LucesSala {
    private int intensidad = 100;

    public void atenuar(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) throw new IllegalArgumentException("Porcentaje inválido");
        this.intensidad = porcentaje;
    }

    public void encenderAlMaximo() { this.intensidad = 100; }
    public int intensidad() { return intensidad; }
}
