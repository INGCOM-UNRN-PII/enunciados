package ar.unrn;
public interface EstadoMaquina {
    String insertarMoneda(MaquinaExpendedora m);
    String expulsarMoneda(MaquinaExpendedora m);
    String dispensar(MaquinaExpendedora m);
    String nombre();
}
