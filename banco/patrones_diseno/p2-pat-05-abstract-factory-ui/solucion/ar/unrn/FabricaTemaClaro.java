package ar.unrn;
public class FabricaTemaClaro implements FabricaComponentesUI {
    @Override public Boton crearBoton() { return new BotonClaro(); }
    @Override public CuadroTexto crearCuadroTexto() { return new CuadroTextoClaro(); }
}
