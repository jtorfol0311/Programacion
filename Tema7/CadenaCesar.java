import java.util.Scanner;

public class CadenaCesar {
    public static void main(String[] args){
        String c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una palabra: ");
        c = sc.nextLine();
        String encriptada = encriptarCadena(c);
        String desencriptada = desencriptarCadena(encriptada);
        System.out.println("La palabra encriptada es: " + encriptada);
        System.out.println("La palabra desencriptada es: " + desencriptada);
    }
    public static String encriptarCadena(String c){
        String resultado = "";
        for(int i = 0; i < c.length(); i++)
            resultado += (char)(c.charAt(i) + 3);
        return resultado;
    }
    public static String desencriptarCadena(String c){
        String resultado = "";
        for(int i = 0; i < c.length(); i++)
            resultado += (char)(c.charAt(i) - 3);
        return resultado;
    }
}