import java.util.Scanner;

public class ArrayMultiplicarX2 {
    public static void main(String[] args){
        int[] n = new int[5];
        int[] m = new int[n.length];
        leerArray(n);
        multiplicaX2(n, m);
    }
    public static int[] leerArray(int[] n){
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < n.length; i ++){
            System.out.println("Dime un numeros: ");
            n[i] = sc.nextInt();
        }
        return n;
    }
    public static int[] multiplicaX2(int[] n, int[] m){
        for(int i = 0; i < n.length; i ++){
            m[i] = 2 * n[i];
            System.out.println(m[i]);   
        }
        return m;
    }
    
}