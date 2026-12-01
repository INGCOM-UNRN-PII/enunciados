package ar.unrn;

public class SistemaAudio {
    private boolean encendido = false;
    private int volumen = 0;

    public void encender() { encendido = true; }
    public void apagar() { encendido = false; }
    public boolean encendido() { return encendido; }
    public int volumen() { return volumen; }
    public void fijarVolumen(int nivel) {
        if (nivel < 0 || nivel > 100) throw new IllegalArgumentException("Volumen fuera de rango");
        this.volumen = nivel;
    }
}
