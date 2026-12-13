import java.util.Scanner;

public class GestionAlmacen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] existencias = new int[3][4][5];
        rellenarExistencias(existencias, sc);
        System.out.println("Introduce el almacén que quieres consultar (1-3):");
        int almacen = sc.nextInt();
        if (almacen >= 1 && almacen <= 3) {
            mostrarAlmacen(existencias, almacen);
        } else {
            System.out.println("Almacén no válido.");
        }
        calcularExistenciasProductos(existencias);
        mayorAlmacen(existencias);
        productosMenosDe10(existencias);
    }
    public static void rellenarExistencias(int[][][] existencias, Scanner sc) {
        for (int i = 0; i < existencias.length; i++) {
            System.out.println("ALMACÉN " + (i + 1));
            for (int j = 0; j < existencias[i].length; j++) {
                System.out.println("Estantería " + (j + 1));
                for (int k = 0; k < existencias[i][j].length; k++) {
                    System.out.println("Unidades del producto " + (k + 1) + ":");
                    existencias[i][j][k] = sc.nextInt();
                }
            }
        }
    }
    public static void mostrarAlmacen(int[][][] existencias, int almacen) {
        System.out.println("EXISTENCIAS DEL ALMACÉN " + almacen);
        for (int j = 0; j < existencias[almacen - 1].length; j++) {
            System.out.println("Estantería " + (j + 1));
            for (int k = 0; k < existencias[almacen - 1][j].length; k++) {
                System.out.println("Producto " + (k + 1) + ": "
                        + existencias[almacen - 1][j][k] + " unidades");
            }
        }
    }
    public static void calcularExistenciasProductos(int[][][] existencias) {
        System.out.println("EXISTENCIAS TOTALES DE CADA PRODUCTO");
        for (int k = 0; k < existencias[0][0].length; k++) {
            int suma = 0;
            for (int i = 0; i < existencias.length; i++) {
                for (int j = 0; j < existencias[i].length; j++) {
                    suma = suma + existencias[i][j][k];
                }
            }
            System.out.println("Producto " + (k + 1) + ": " + suma + " unidades");
        }
    }
    public static void mayorAlmacen(int[][][] existencias) {
        int mayor = 0;
        int almacenMayor = 0;
        for (int i = 0; i < existencias.length; i++) {
            int suma = 0;
            for (int j = 0; j < existencias[i].length; j++) {
                for (int k = 0; k < existencias[i][j].length; k++) {
                    suma = suma + existencias[i][j][k];
                }
            }
            if (suma > mayor) {
                mayor = suma;
                almacenMayor = i;
            }
        }
        System.out.println("ALMACÉN CON MÁS UNIDADES");
        System.out.println("Almacén: " + (almacenMayor + 1));
        System.out.println("Total de unidades: " + mayor);
    }
    public static void productosMenosDe10(int[][][] existencias) {
        System.out.println("PRODUCTOS CON MENOS DE 10 UNIDADES");
        for (int i = 0; i < existencias.length; i++) {
            for (int j = 0; j < existencias[i].length; j++) {
                for (int k = 0; k < existencias[i][j].length; k++) {
                    if (existencias[i][j][k] < 10) {
                        System.out.println("Almacén " + (i + 1)
                                + ", estantería " + (j + 1)
                                + ", producto " + (k + 1)
                                + ": " + existencias[i][j][k] + " unidades");
                    }
                }
            }
        }
    }
}