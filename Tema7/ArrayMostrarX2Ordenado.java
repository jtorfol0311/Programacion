import java.util.Scanner;

public class ArrayMostrarX2Ordenado {
    public static void main(String[] args){
        int[] n = new int[5];
        int[] m = new int[n.length];
        int[] o = new int[n.length];
        leerArray(n);
        multiplicaX2(n, m);
        mostrarOrdenado(m, o);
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
        }
        return m;
    }
    public static int[] mostrarOrdenado(int[] m, int[] o){
        int temp;
        for(int j = 0; j < m.length - 1; j++)
        for(int k = j + 1; k < m.length; k++)
            if(m[j] > m[k]){
                temp = m[j];
                m[j] = m[k];
                m[k] = temp;
            }
        for(int i = 0; i < o.length; i++){
            o[i] = m[i];
            System.out.println(o[i]);
        } 
        return o;
    }
}