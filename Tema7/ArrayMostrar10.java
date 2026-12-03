import java.util.Scanner;

public class ArrayMostrar10 {
    public static void main(String[] args){
        int[] primero = new int[5];
        int[] segundo = new int[5];
        int[] tercero = new int[10];
        leerArrayPrimero(primero);
        leerArraySegundo(segundo);
        almacenarArray(primero, segundo, tercero);
        mostrarArray(tercero);
    }
    public static int[] leerArrayPrimero(int[] primero){
        Scanner sc = new Scanner(System.in);
        System.out.println("Rellena el primer Array: ");
        for(int i = 0; i < primero.length; i ++){
            System.out.println("Dime un numeros: ");
            primero[i] = sc.nextInt();
        }
        return primero;
    }
    public static int[] leerArraySegundo(int[] segundo){
        Scanner sc = new Scanner(System.in);
        System.out.println("Rellena el segundo Array: ");
        for(int i = 0; i < segundo.length; i++){
            System.out.println("Dime un numero: ");
            segundo[i] = sc.nextInt();
        }
        return segundo;
    }
    public static int[] almacenarArray(int[] primero, int[] segundo, int[] tercero){
        for(int i = 0; i < primero.length; i++){
            tercero[i] = primero[i];
        }
        for(int j = 0; j < segundo.length; j++){
            tercero[primero.length + j] = segundo[j];
        }
        return tercero;
    }
    public static int[] mostrarArray(int[] tercero){
        for(int i = 0; i < tercero.length; i++){
            System.out.println(tercero[i]);
        }
        return tercero;
    }
}