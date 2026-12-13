import java.util.Scanner;

public class MatrizMultiplicada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz1 = new int[3][3];
        int[][] matriz2 = new int[3][3];
        int[][] resultado = new int[3][3];
        System.out.println("Introduce los valores de la primera matriz:");
        rellenarMatriz(matriz1, sc);
        System.out.println("Introduce los valores de la segunda matriz:");
        rellenarMatriz(matriz2, sc);
        multiplicarMatrices(matriz1, matriz2, resultado);
        System.out.println("Primera matriz:");
        mostrarMatriz1(matriz1);
        System.out.println("Segunda matriz:");
        mostrarMatriz2(matriz2);
        System.out.println("Matriz resultante:");
        mostrarResultado(resultado);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static void multiplicarMatrices(int[][] matriz1, int[][] matriz2, int[][] resultado) {
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz2[i].length; j++) {
                resultado[i][j] = 0;
                for (int k = 0; k < matriz1[i].length; k++) {
                    resultado[i][j] = resultado[i][j] + matriz1[i][k] * matriz2[k][j];
                }
            }
        }
    }
    public static void mostrarMatriz1(int[][] matriz1) {
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                System.out.print(matriz1[i][j] + "\t");
            }
            System.out.println();
        }
    }
    public static void mostrarMatriz2(int[][] matriz2) {
        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[i].length; j++) {
                System.out.print(matriz2[i][j] + "\t");
            }
            System.out.println();
        }
    }
    public static void mostrarResultado(int[][] resultado) {
        for (int i = 0; i < resultado.length; i++) {
            for (int j = 0; j < resultado[i].length; j++) {
                System.out.print(resultado[i][j] + "\t");
            }
            System.out.println();
        }
    }
}