import java.util.Scanner;

public class Interruptores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        boolean encontrado = false;
        System.out.println("Introduce un número (27 para terminar):");
        numero = sc.nextInt();
        while (numero != 27) {
            if (numero == 14) {
                encontrado = true;
            }
            System.out.println("Introduce otro número (27 para terminar):");
            numero = sc.nextInt();
        }
        if (encontrado == true) {
            System.out.println("Se ha leído el número 14.");
        } else {
            System.out.println("No se ha leído el número 14.");
        }
    }
}
