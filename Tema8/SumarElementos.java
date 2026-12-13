import java.util.Scanner;

public class SumarElementos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][5];
        rellenarMatriz(matriz, sc);
        int suma = sumarElementos(matriz);
        System.out.println("La suma de todos los elementos es: " + suma);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static int sumarElementos(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                suma = suma + matriz[i][j];
            }
        }
        return suma;
    }
}