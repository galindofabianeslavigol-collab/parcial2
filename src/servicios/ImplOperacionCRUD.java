package servicios;

import modelo.Producto;

public class ImplOperacionCRUD implements OperacionesCRUD {

    private static final int MAX_PRODUCTOS = 100;
    private Producto[] productos;
    private int contador;

    public ImplOperacionCRUD() {
        productos = new Producto[MAX_PRODUCTOS];
        contador = 0;
    }

    @Override
    public boolean agregarProducto(Producto producto) {
        if (contador >= MAX_PRODUCTOS) {
            return false; // Arreglo lleno
        }
        productos[contador] = producto;
        contador++;
        return true;
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (productos[i] != null && productos[i].getCodigo().equals(codigo)) {
                return productos[i];
            }
        }
        return null; // No encontrado
    }

    @Override
    public boolean modificarProducto(String codigo, Producto productoModificado) {
        for (int i = 0; i < contador; i++) {
            if (productos[i] != null && productos[i].getCodigo().equals(codigo)) {
                productos[i] = productoModificado;
                return true;
            }
        }
        return false; // No encontrado
    }

    @Override
    public boolean eliminarProducto(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (productos[i] != null && productos[i].getCodigo().equals(codigo)) {
                // Mover elementos hacia atrás para llenar el espacio
                for (int j = i; j < contador - 1; j++) {
                    productos[j] = productos[j + 1];
                }
                productos[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false; // No encontrado
    }

    @Override
    public Producto[] listarProductos() {
        Producto[] listaActual = new Producto[contador];
        for (int i = 0; i < contador; i++) {
            listaActual[i] = productos[i];
        }
        return listaActual;
    }
}
