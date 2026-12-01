package ar.unrn;

public enum FormatoSalto {
    LF("\n"),
    CRLF("\r\n");

    private final String secuencia;

    FormatoSalto(String secuencia) {
        this.secuencia = secuencia;
    }

    public String secuencia() {
        return secuencia;
    }
}
