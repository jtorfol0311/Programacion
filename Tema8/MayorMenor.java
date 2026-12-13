import java.util.Scanner;

public class MayorMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][4];
        rellenarMatriz(matriz, sc);
        buscarMayorMenor(matriz);
    }
    public static void rellenarMatriz(int[][] matriz, Scanner sc) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Introduce el valor de [" + i + "][" + j + "]:");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
    public static void buscarMayorMenor(int[][] matriz) {
        int mayor = matriz[0][0];
        int menor = matriz[0][0];
        int filaMayor = 0;
        int columnaMayor = 0;
        int filaMenor = 0;
        int columnaMenor = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                    filaMayor = i;
                    columnaMayor = j;
                }
                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                    filaMenor = i;
                    columnaMenor = j;
                }
            }
        }
        System.out.println("El número mayor es: " + mayor);
        System.out.println("Su posición es: [" + filaMayor + "][" + columnaMayor + "]");
        System.out.println("El número menor es: " + menor);
        System.out.println("Su posición es: [" + filaMenor + "][" + columnaMenor + "]");
    }
}
