import java.util.Scanner;

public class Contadores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena;
        char caracter;
        int contador = 0;
        int i = 0;
        System.out.println("Introduce una cadena:");
        cadena = sc.nextLine();
        while (i < cadena.length()) {
            caracter = cadena.charAt(i);
            if (caracter == 'a' || caracter == 'e' ||
                caracter == 'i' || caracter == 'o' ||
                caracter == 'u' || caracter == 'A' ||
                caracter == 'E' || caracter == 'I' ||
                caracter == 'O' || caracter == 'U') {
                contador++;
            }
            i++;
        }
        System.out.println("Número de vocales: " + contador);
    }
}
