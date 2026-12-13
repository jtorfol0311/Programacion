import java.util.Scanner;

public class Ejercicio5T2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int decimal = 0;
        int potencia = 1;
        System.out.println("Introduce un numero binario de hasta 8 cifras:");
        numero = sc.nextInt();
        while (numero > 0) {
            int digito = numero % 10;
            decimal = decimal + digito * potencia;
            potencia = potencia * 2;
            numero = numero / 10;
        }
        System.out.println("El numero decimal es: " + decimal);
    }
}