package servicios;

import modelo.Producto;

public interface OperacionesCRUD {

    // Crear producto, retorna true si se agregó con éxito, false si no (ejemplo: arreglo lleno)
    boolean agregarProducto(Producto producto);

    // Buscar producto por código, retorna el producto o null si no existe
    Producto buscarPorCodigo(String codigo);

    // Modificar producto por código, retorna true si se modificó, false si no se encontró
    boolean modificarProducto(String codigo, Producto productoModificado);

    // Eliminar producto por código, retorna true si se eliminó, false si no se encontró
    boolean eliminarProducto(String codigo);

    // Listar todos los productos, retorna arreglo de productos (puede contener nulls)
    Producto[] listarProductos();
}
