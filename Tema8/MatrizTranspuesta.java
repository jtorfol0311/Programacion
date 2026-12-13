import java.util.Scanner;

public class MatrizTranspuesta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][4];
        int[][] transpuesta = new int[4][3];
        rellenarMatriz(matriz, sc);
        transponerMatriz(matriz, transpuesta);
        System.out.println("Matriz original:");
        mostrarMatriz(matriz);
        System.out.println("Matriz transpuesta:");
        mostrarTranspuesta(transpuesta);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static void transponerMatriz(int[][] matriz, int[][] transpuesta) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                transpuesta[j][i] = matriz[i][j];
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
    public static void mostrarTranspuesta(int[][] transpuesta) {
        for (int i = 0; i < transpuesta.length; i++) {
            for (int j = 0; j < transpuesta[i].length; j++) {
                System.out.print(transpuesta[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
