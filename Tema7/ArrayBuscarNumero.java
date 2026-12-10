import java.util.Scanner;

public class ArrayBuscarNumero {
    public static void main(String[] args){
        int[] n = new int[20];
        leerArray(n);
        buscarNumero(n);
    }
    public static int[] leerArray(int[] n){
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < n.length; i++){
            System.out.println("Dime un numero: ");
            n[i] = sc.nextInt();
        }
        return n;
    }
    public static int[] buscarNumero(int[] n){
        Scanner sc = new Scanner(System.in);
        int key;
        boolean b = false;
        System.out.println("Dime que numero buscas: ");
        key = sc.nextInt();
        for(int i = 0; i < n.length; i++){
            if(n[i] == key){
                b = true;
            }
        }
        if(b == true){
            System.out.println("El numero " + key + " se a encontrado");
        } else {
            System.out.println("El numero " + key + " no se a encontrado");
        }
        return n;
    }
}