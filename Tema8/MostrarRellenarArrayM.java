import java.util.Scanner;

public class MostrarRellenarArrayM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int filas, columnas;
        System.out.println("Introduce el número de filas:");
        filas = sc.nextInt();
        System.out.println("Introduce el número de columnas:");
        columnas = sc.nextInt();
        int[][] matriz = new int[filas][columnas];
        rellenarMatriz(matriz, sc);
        System.out.println("La matriz introducida es:");
        mostrarMatriz(matriz);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
