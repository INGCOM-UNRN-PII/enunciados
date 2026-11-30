package ar.unrn;
public interface EscritorProductos {
    void guardar(Producto producto);
    boolean eliminar(String codigo);
}
