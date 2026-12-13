import java.util.Scanner;

public class CalcularDiagonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        rellenarMatriz(matriz, sc);
        mostrarPrincipal(matriz);
        mostrarSecundaria(matriz);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static void mostrarPrincipal(int[][] matriz) {
        int suma = 0;
        System.out.println("Diagonal principal:");
        for (int i = 0; i < matriz.length; i++) {
            System.out.print(matriz[i][i] + " ");
            suma = suma + matriz[i][i];
        }
        System.out.println();
        System.out.println("Suma de la diagonal principal: " + suma);
    }
    public static void mostrarSecundaria(int[][] matriz) {
        int suma = 0;
        System.out.println("Diagonal secundaria:");
        for (int i = 0; i < matriz.length; i++) {
            System.out.print(matriz[i][matriz.length - 1 - i] + " ");
            suma = suma + matriz[i][matriz.length - 1 - i];
        }
        System.out.println();
        System.out.println("Suma de la diagonal secundaria: " + suma);
    }
}
