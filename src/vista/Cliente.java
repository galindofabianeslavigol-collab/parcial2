package vista;

import modelo.*;
import servicios.*;

import java.util.Scanner;

public class Cliente {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ImplOperacionCRUD servicio = new ImplOperacionCRUD();

    // Proveedor predefinido
    private static final Proveedor proveedor1 = new Proveedor(1, "ProveedorX", "Colombia");

    public static void main(String[] args) {
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Ingrese una opción:");

            switch (opcion) {
                case 1:
                    crearElectronico();
                    break;
                case 2:
                    listarProductos();
                    break;
                case 3:
                    crearRopa();
                    break;
                case 4:
                    listarProductos();
                    break;
                case 5:
                    listarElectronicoEspecifico();
                    break;
                case 6:
                    // Aquí puedes agregar serialización si la implementas
                    System.out.println("Funcionalidad de guardar en archivo pendiente.");
                    break;
                case 7:
                    salir = true;
                    System.out.println("Saliendo de la aplicación...");
                    break;
                case 8:
                    modificarRopa();
                     break;    
                case 9:
    eliminarElectronico();
    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Menú Tienda Online ===");
        System.out.println("1. Crear objeto electrónico");
        System.out.println("2. Listar todos los productos");
        System.out.println("3. Crear objeto ropa");
        System.out.println("4. Listar todos los productos");
        System.out.println("5. Listar un electrónico específico");
        System.out.println("6. Guardar en archivo (pendiente)");
        System.out.println("7. Salir");
         System.out.println("8. Modificar una ropa"); 
         System.out.println("9. Eliminar un electrónico");
    }

    private static void crearElectronico() {
        System.out.println("--- Crear Electrónico ---");
        String codigo = leerCadena("Código:");
        String nombre = leerCadena("Nombre:");
        double precio = leerDouble("Precio:");
        int stock = leerEntero("Stock:");
        int garantia = leerEntero("Garantía (meses):");

        Electronico e = new Electronico(codigo, nombre, precio, stock, proveedor1, garantia);
        if (servicio.agregarProducto(e)) {
            System.out.println("Electrónico agregado exitosamente.");
        } else {
            System.out.println("No se pudo agregar el electrónico. Arreglo lleno.");
        }
    }

    private static void crearRopa() {
        System.out.println("--- Crear Ropa ---");
        String codigo = leerCadena("Código:");
        String nombre = leerCadena("Nombre:");
        double precio = leerDouble("Precio:");
        int stock = leerEntero("Stock:");
        String talla = leerCadena("Talla (S, M, L, XL):");

        Ropa r = new Ropa(codigo, nombre, precio, stock, proveedor1, talla);
        if (servicio.agregarProducto(r)) {
            System.out.println("Ropa agregada exitosamente.");
        } else {
            System.out.println("No se pudo agregar la ropa. Arreglo lleno.");
        }
    }

    private static void listarProductos() {
        System.out.println("--- Listar Productos ---");
        Producto[] productos = servicio.listarProductos();
        if (productos.length == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    private static void listarElectronicoEspecifico() {
        System.out.println("--- Buscar Electrónico por código ---");
        String codigo = leerCadena("Ingrese código del electrónico:");
        Producto p = servicio.buscarPorCodigo(codigo);
        if (p == null) {
            System.out.println("No se encontró ningún producto con ese código.");
        } else if (p instanceof Electronico) {
            System.out.println(p);
        } else {
            System.out.println("El producto encontrado no es un electrónico.");
        }
    }

    // Métodos para leer datos con validación simple
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje + " ");
        while (!scanner.hasNextInt()) {
            System.out.println("Debe ingresar un número entero válido.");
            scanner.next();
            System.out.print(mensaje + " ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static double leerDouble(String mensaje) {
        System.out.print(mensaje + " ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Debe ingresar un número válido.");
            scanner.next();
            System.out.print(mensaje + " ");
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    private static String leerCadena(String mensaje) {
        System.out.print(mensaje + " ");
        return scanner.nextLine();
    }
    private static void modificarRopa() {
    System.out.println("--- Modificar Ropa ---");
    String codigo = leerCadena("Ingrese el código de la ropa a modificar:");
    Producto p = servicio.buscarPorCodigo(codigo);

    if (p == null) {
        System.out.println("No se encontró una ropa con ese código.");
    } else if (p instanceof Ropa) {
        String nuevoNombre = leerCadena("Nuevo nombre:");
        double nuevoPrecio = leerDouble("Nuevo precio:");
        int nuevoStock = leerEntero("Nuevo stock:");
        String nuevaTalla = leerCadena("Nueva talla (S, M, L, XL):");

        Ropa nuevaRopa = new Ropa(codigo, nuevoNombre, nuevoPrecio, nuevoStock, proveedor1, nuevaTalla);
        boolean modificado = servicio.modificarProducto(codigo, nuevaRopa);

        if (modificado) {
            System.out.println("Ropa modificada exitosamente.");
        } else {
            System.out.println("No se pudo modificar la ropa.");
        }
    } else {
        System.out.println("El producto con ese código no es una ropa.");
    }
}
private static void eliminarElectronico() {
    System.out.println("--- Eliminar Electrónico ---");
    String codigo = leerCadena("Ingrese el código del electrónico a eliminar:");
    Producto p = servicio.buscarPorCodigo(codigo);

    if (p == null) {
        System.out.println("No se encontró ningún producto con ese código.");
    } else if (p instanceof Electronico) {
        boolean eliminado = servicio.eliminarProducto(codigo);
        if (eliminado) {
            System.out.println("Electrónico eliminado exitosamente.");
        } else {
            System.out.println("No se pudo eliminar el electrónico.");
        }
    } else {
        System.out.println("El producto con ese código no es un electrónico.");
    }
}
}
