package modelo;

import java.io.Serializable;

public abstract class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int stock;
    protected Proveedor proveedor;

    public Producto(String codigo, String nombre, double precio, int stock, Proveedor proveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.proveedor = proveedor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    // Métodos para modificar atributos, retornan el objeto modificado (no void)
    public Producto setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public Producto setPrecio(double precio) {
        this.precio = precio;
        return this;
    }

    public Producto setStock(int stock) {
        this.stock = stock;
        return this;
    }

    public Producto setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
        return this;
    }

    // Método abstracto para obligar implementación en subclases
    @Override
    public abstract String toString();
}
