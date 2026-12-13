import java.util.Scanner;

public class MatrizSimetrica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        rellenarMatriz(matriz, sc);
        comprobarSimetria(matriz);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static void comprobarSimetria(int[][] matriz) {
        boolean simetrica = true;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    simetrica = false;
                }
            }
        }
        if (simetrica == true) {
            System.out.println("La matriz es simétrica.");
        } else {
            System.out.println("La matriz no es simétrica.");
        }
    }
}