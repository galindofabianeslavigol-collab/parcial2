package modelo;

public class Ropa extends Producto {

    private String talla;

    public Ropa(String codigo, String nombre, double precio, int stock, Proveedor proveedor, String talla) {
        super(codigo, nombre, precio, stock, proveedor);
        this.talla = talla;
    }

    public String getTalla() {
        return talla;
    }

    // Setter que retorna el objeto para evitar void
    public Ropa setTalla(String talla) {
        this.talla = talla;
        return this;
    }

    @Override
    public String toString() {
        return "Ropa{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", proveedor=" + proveedor.getNombre() + " (" + proveedor.getPais() + ")" +
                ", talla='" + talla + '\'' +
                '}';
    }
}
