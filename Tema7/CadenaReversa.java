import java.util.Scanner;

public class CadenaReversa {
    public static void main(String[] args){
        String c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una palabra: ");
        c = sc.nextLine();
        reversa(c);
    }
    public static void reversa(String c){
        for(int i = c.length() - 1; i >= 0; i--)
            System.out.print(c.charAt(i));
    }
}