import java.util.Scanner;

public class ArrayOrdenado{
    public static void main(String[] args){
        int[] n = new int[5];
        leerArray(n);
        mostrarOrdenado(n);
    }
    public static int[] leerArray(int[] n){
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < n.length; i++){
            System.out.println("Dime un numero: ");
            n[i] = sc.nextInt();
        }
        return n;
    }
    public static int[] mostrarOrdenado(int[] n){
        int temp;
        for(int i = 0; i < n.length - 1; i++)
        for(int j = i + 1; j < n.length; j++)
            if(n[i] > n[j]){
                temp = n[i];
                n[i] = n[j];
                n[j] = temp;
            }
        for(int k = 0; k < n.length; k++){
            System.out.println(n[k]);
        }
        return n;
    }
}