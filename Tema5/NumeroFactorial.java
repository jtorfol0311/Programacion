import java.util.Scanner;

public class NumeroFactorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int factorial = 1;
        System.out.println("Introduce un número entero positivo:");
        numero = sc.nextInt();
        for (int i = 1; i <= numero; i++) {
            factorial = factorial * i;
            System.out.println("El factorial de " + i + " es: " + factorial);
        }
    }
}
