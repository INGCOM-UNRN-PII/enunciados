package ar.unrn;

public class Proyector {
    private boolean encendido = false;
    private String entrada = "HDMI1";

    public void encender() { encendido = true; }
    public void apagar() { encendido = false; }
    public boolean encendido() { return encendido; }
    public String entrada() { return entrada; }
    public void seleccionarEntrada(String entrada) {
        if (entrada == null || entrada.isBlank()) throw new IllegalArgumentException("Entrada inválida");
        this.entrada = entrada;
    }
}
