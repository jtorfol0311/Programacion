public class VectorCaracteres {
    public static void main(String[] args){
        char[] caracteres = new char[100];
        int[] frecuencia = new int[5];
        char[] vocales = {'a', 'e', 'i', 'o', 'u'};
        caracterAleatorio(caracteres, vocales, frecuencia);
    }
    public static void caracterAleatorio(char[] caracteres, char[] vocales, int[] frecuencia){
        int aleatorio;
        for(int i = 0; i < caracteres.length; i++){
            aleatorio = (int)(Math.random() * 5);
            caracteres[i] = vocales[aleatorio];
        }
        contarVocales(caracteres, frecuencia);
    }
    public static void contarVocales(char[] caracteres, int[] frecuencia){
        for(int i = 0; i < caracteres.length; i++){
            switch (caracteres[i]){
                case 'a':
                    frecuencia[0]++;
                break;
                case 'e':
                    frecuencia[1]++;
                break;
                case 'i':
                    frecuencia[2]++;
                break;
                case 'o':
                    frecuencia[3]++;
                break;
                case 'u':
                    frecuencia[4]++;
                break;
            }
        }
        System.out.print("La vocal 'a' aparece " + frecuencia[0] + " veces, la vocal 'e' aparece " + frecuencia[1] + " veces, la vocal 'i' aparece " + frecuencia[2] + " veces, la vocal 'o' aparece " + frecuencia[3] + " veces y la vocal 'u' aparece " + frecuencia[4] + " veces");
    }
}