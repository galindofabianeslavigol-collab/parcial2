package modelo;

import java.io.Serializable;
import modelo.Proveedor;

public class Electronico extends Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    private int garantiaMeses;

    public Electronico(String codigo, String nombre, double precio, int stock, Proveedor proveedor, int garantiaMeses) {
        super(codigo, nombre, precio, stock, proveedor);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    // Setter que retorna objeto para no usar void
    public Electronico setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
        return this;
    }

    @Override
    public String toString() {
        return "Electronico{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", proveedor=" + proveedor.getNombre() + " (" + proveedor.getPais() + ")" +
                ", garantiaMeses=" + garantiaMeses +
                '}';
    }
}
