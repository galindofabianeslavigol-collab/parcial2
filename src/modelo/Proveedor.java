package modelo;

import java.io.Serializable;

public class Proveedor implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String pais;

    public Proveedor(int id, String nombre, String pais) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
    }

    public int getId() {
        return id;
    }

    public Proveedor setId(int id) {
        this.id = id;
        return this;
    }

    public String getNombre() {
        return nombre;
    }

    public Proveedor setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public String getPais() {
        return pais;
    }

    public Proveedor setPais(String pais) {
        this.pais = pais;
        return this;
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", pais='" + pais + '\'' +
                '}';
    }
}
