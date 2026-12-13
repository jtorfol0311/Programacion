import java.util.Scanner;

public class TiendaComestibles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombre = new String[10];
        double[] precio = new double[10];
        int[] stock = new int[10];
        int contador = 0;
        int opcion;
        do {
            System.out.println("--- MENU TIENDA ---");
            System.out.println("1. Dar de alta un producto");
            System.out.println("2. Buscar un producto");
            System.out.println("3. Modificar stock y precio");
            System.out.println("4. Salir");
            System.out.println("Elige una opcion:");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    contador = altaProducto(nombre, precio, stock, contador);
                    break;
                case 2:
                    buscarProducto(nombre, precio, stock, contador);
                    break;
                case 3:
                    modificarProducto(nombre, precio, stock, contador);
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 4);
    }
    public static int altaProducto(String[] nombre, double[] precio, int[] stock, int contador) {
        Scanner sc = new Scanner(System.in);
        if (contador < nombre.length) {
            System.out.println("Introduce el nombre del producto:");
            nombre[contador] = sc.nextLine();
            System.out.println("Introduce el precio:");
            precio[contador] = sc.nextDouble();
            System.out.println("Introduce la cantidad en stock:");
            stock[contador] = sc.nextInt();
            contador++;
            System.out.println("Producto añadido correctamente.");
        } else {
            System.out.println("No hay espacio para mas productos.");
        }
        return contador;
    }
    public static void buscarProducto(String[] nombre, double[] precio, int[] stock, int contador) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el producto que quieres buscar:");
        String buscar = sc.nextLine();
        for (int i = 0; i < contador; i++) {
            if (nombre[i].equalsIgnoreCase(buscar)) {
                System.out.println("Nombre: " + nombre[i]);
                System.out.println("Precio: " + precio[i]);
                System.out.println("Stock: " + stock[i]);
                return;
            }
        }
        System.out.println("Producto no encontrado.");
    }
    public static void modificarProducto(String[] nombre, double[] precio, int[] stock, int contador) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el producto que quieres modificar:");
        String buscar = sc.nextLine();
        for (int i = 0; i < contador; i++) {
            if (nombre[i].equalsIgnoreCase(buscar)) {
                System.out.println("Introduce el nuevo precio:");
                precio[i] = sc.nextDouble();
                System.out.println("Introduce el nuevo stock:");
                stock[i] = sc.nextInt();
                System.out.println("Producto modificado correctamente.");
                return;
            }
        }
        System.out.println("Producto no encontrado.");
    }
}