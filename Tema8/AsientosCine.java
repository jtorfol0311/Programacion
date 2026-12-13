import java.util.Scanner;

public class AsientosCine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] asientos = new int[8][10];
        int opcion;
        int fila;
        int columna;
        do {
            System.out.println("--- GESTIÓN DEL CINE ---");
            System.out.println("1. Mostrar sala");
            System.out.println("2. Reservar asiento");
            System.out.println("3. Cancelar reserva");
            System.out.println("4. Contar asientos libres y ocupados");
            System.out.println("5. Salir");
            System.out.println("Elige una opción:");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    mostrarSala(asientos);
                    break;
                case 2:
                    System.out.println("Introduce la fila (0-7):");
                    fila = sc.nextInt();
                    System.out.println("Introduce la columna (0-9):");
                    columna = sc.nextInt();
                    reservarAsiento(asientos, fila, columna);
                    break;
                case 3:
                    System.out.println("Introduce la fila (0-7):");
                    fila = sc.nextInt();
                    System.out.println("Introduce la columna (0-9):");
                    columna = sc.nextInt();
                    cancelarReserva(asientos, fila, columna);
                    break;
                case 4:
                    contarAsientos(asientos);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción incorrecta.");
            }
        } while (opcion != 5);
    }
    public static void mostrarSala(int[][] asientos) {
        System.out.println("ESTADO DE LA SALA");
        System.out.println("0 = Libre | 1 = Ocupado");
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                System.out.print(asientos[i][j] + "  ");
            }
            System.out.println();
        }
    }
    public static void reservarAsiento(int[][] asientos, int fila, int columna) {
        if (fila >= 0 && fila < 8 && columna >= 0 && columna < 10) {
            if (asientos[fila][columna] == 0) {
                asientos[fila][columna] = 1;
                System.out.println("Reserva realizada correctamente.");
            } else {
                System.out.println("Ese asiento ya está ocupado.");
            }
        } else {
            System.out.println("La fila o columna no es válida.");
        }
    }
    public static void cancelarReserva(int[][] asientos, int fila, int columna) {
        if (fila >= 0 && fila < 8 && columna >= 0 && columna < 10) {
            if (asientos[fila][columna] == 1) {
                asientos[fila][columna] = 0;
                System.out.println("Reserva cancelada correctamente.");
            } else {
                System.out.println("Ese asiento ya está libre.");
            }
        } else {
            System.out.println("La fila o columna no es válida.");
        }
    }
    public static void contarAsientos(int[][] asientos) {
        int libres = 0;
        int ocupados = 0;
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                if (asientos[i][j] == 0) {
                    libres++;
                } else {
                    ocupados++;
                }
            }
        }
        System.out.println("Asientos libres: " + libres);
        System.out.println("Asientos ocupados: " + ocupados);
    }
}