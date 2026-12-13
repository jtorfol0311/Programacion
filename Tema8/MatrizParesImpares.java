public class MatrizParesImpares {
    public static void main(String[] args) {
        int[][] matriz = new int[5][5];
        generarMatriz(matriz);
        mostrarMatriz(matriz);
        contarParesImpares(matriz);
    }
    public static void generarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int) (Math.random() * 100) + 1;
            }
        }
    }
    public static void mostrarMatriz(int[][] matriz) {
        System.out.println("Matriz generada:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
    public static void contarParesImpares(int[][] matriz) {
        int pares = 0;
        int impares = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }
        }
        double porcentaje = (pares * 100.0) / 25;
        System.out.println("Cantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);
        System.out.println("Porcentaje de números pares: " + porcentaje + "%");
    }
}