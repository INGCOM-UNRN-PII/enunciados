package ar.unrn;

public class ControlRemoto {
    private boolean encendido = false;
    private int canal = 1;
    private int volumen = 20;
    private boolean muteado = false;

    public void toggleEncendido() {
        encendido = !encendido;
    }

    public void subirCanal() {
        exigirEncendido();
        canal = (canal == 999) ? 1 : canal + 1;
    }

    public void bajarCanal() {
        exigirEncendido();
        canal = (canal == 1) ? 999 : canal - 1;
    }

    public void irACanal(int canal) {
        exigirEncendido();
        if (canal < 1 || canal > 999) {
            throw new IllegalArgumentException("Canal fuera de rango: " + canal);
        }
        this.canal = canal;
    }

    public void subirVolumen() {
        exigirEncendido();
        if (volumen < 100) {
            volumen++;
        }
        muteado = false;
    }

    public void bajarVolumen() {
        exigirEncendido();
        if (volumen > 0) {
            volumen--;
        }
        muteado = false;
    }

    public void toggleMute() {
        exigirEncendido();
        muteado = !muteado;
    }

    public int volumenEfectivo() {
        if (!encendido || muteado) {
            return 0;
        }
        return volumen;
    }

    public boolean estaEncendido() {
        return encendido;
    }

    public boolean estaMuteado() {
        return muteado;
    }

    public int canalActual() {
        return canal;
    }

    public int volumenActual() {
        return volumen;
    }

    private void exigirEncendido() {
        if (!encendido) {
            throw new IllegalStateException("El televisor está apagado");
        }
    }
}
