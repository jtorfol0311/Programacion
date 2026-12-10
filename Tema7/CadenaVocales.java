import java.util.Scanner;

public class CadenaVocales {
    public static void main(String[] args){
        String c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una palabra: ");
        c = sc.nextLine();
        contarVocales(c);
    }
    public static void contarVocales(String c){
        int count = 0;
        for(int i = 0; i < c.length(); i++){
            if(Character.toLowerCase(c.charAt(i)) == 'a' || 
               Character.toLowerCase(c.charAt(i)) == 'e' || 
               Character.toLowerCase(c.charAt(i)) == 'i' || 
               Character.toLowerCase(c.charAt(i)) == 'o' || 
               Character.toLowerCase(c.charAt(i)) == 'u'){
                count++;
            }
        }
        System.out.println("Tiene " + count + " vocales");
    }
}