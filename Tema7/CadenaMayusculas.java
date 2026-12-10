import java.util.Scanner;

public class CadenaMayusculas {
    public static void main(String[] args){
        String c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una palabra: ");
        c = sc.nextLine();
        contarMayusculas(c);
    }
    public static void contarMayusculas(String c){
        int count = 0;
        for(int i = 0; i < c.length(); i++){
            if(c.charAt(i) == Character.toUpperCase(c.charAt(i))){
                count++;
            }
        }
        System.out.println("Tiene " + count + " Mayusculas");
    }
}