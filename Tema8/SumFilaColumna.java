import java.util.Scanner;

public class SumFilaColumna {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        rellenarMatriz(matriz, sc);
        sumarFilas(matriz);
        sumarColumnas(matriz);
        int sumaTotal = sumarTotal(matriz);
        System.out.println("La suma total es: " + sumaTotal);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static void sumarFilas(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            int suma = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                suma = suma + matriz[i][j];
            }
            System.out.println("La suma de la fila " + i + " es: " + suma);
        }
    }
    public static void sumarColumnas(int[][] matriz) {
        for (int j = 0; j < matriz[0].length; j++) {
            int suma = 0;
            for (int i = 0; i < matriz.length; i++) {
                suma = suma + matriz[i][j];
            }
            System.out.println("La suma de la columna " + j + " es: " + suma);
        }
    }
    public static int sumarTotal(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                suma = suma + matriz[i][j];
            }
        }
        return suma;
    }
}
