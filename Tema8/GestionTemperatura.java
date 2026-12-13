import java.util.Scanner;

public class GestionTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][][] temperaturas = new double[3][7][3];
        rellenarTemperaturas(temperaturas, sc);
        mostrarTemperaturas(temperaturas);
        mediaCiudades(temperaturas);
        maxMinCiudades(temperaturas);
        diaTemperaturaMaxima(temperaturas);
        mediaTotal(temperaturas);
    }
    public static void rellenarTemperaturas(double[][][] temperaturas, Scanner sc) {
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.println("Ciudad " + (i + 1));
            for (int j = 0; j < temperaturas[i].length; j++) {
                System.out.println("Día " + (j + 1));
                for (int k = 0; k < temperaturas[i][j].length; k++) {
                    System.out.println("Introduce la temperatura " + (k + 1) + ":");
                    temperaturas[i][j][k] = sc.nextDouble();
                }
            }
        }
    }
    public static void mostrarTemperaturas(double[][][] temperaturas) {
        System.out.println("TEMPERATURAS REGISTRADAS");
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.println("Ciudad " + (i + 1));
            for (int j = 0; j < temperaturas[i].length; j++) {
                System.out.print("Día " + (j + 1) + ": ");
                for (int k = 0; k < temperaturas[i][j].length; k++) {
                    System.out.print(temperaturas[i][j][k] + "  ");
                }
                System.out.println();
            }
        }
    }
    public static void mediaCiudades(double[][][] temperaturas) {
        System.out.println("MEDIA DE CADA CIUDAD");
        for (int i = 0; i < temperaturas.length; i++) {
            double suma = 0;
            int contador = 0;
            for (int j = 0; j < temperaturas[i].length; j++) {
                for (int k = 0; k < temperaturas[i][j].length; k++) {
                    suma = suma + temperaturas[i][j][k];
                    contador++;
                }
            }
            double media = suma / contador;
            System.out.println("Ciudad " + (i + 1) + ": " + media);
        }
    }
    public static void maxMinCiudades(double[][][] temperaturas) {
        System.out.println("MÁXIMAS Y MÍNIMAS DE CADA CIUDAD");
        for (int i = 0; i < temperaturas.length; i++) {
            double maxima = temperaturas[i][0][0];
            double minima = temperaturas[i][0][0];
            for (int j = 0; j < temperaturas[i].length; j++) {
                for (int k = 0; k < temperaturas[i][j].length; k++) {
                    if (temperaturas[i][j][k] > maxima) {
                        maxima = temperaturas[i][j][k];
                    }
                    if (temperaturas[i][j][k] < minima) {
                        minima = temperaturas[i][j][k];
                    }
                }
            }
            System.out.println("Ciudad " + (i + 1));
            System.out.println("Temperatura máxima: " + maxima);
            System.out.println("Temperatura mínima: " + minima);
        }
    }
    public static void diaTemperaturaMaxima(double[][][] temperaturas) {
        double maxima = temperaturas[0][0][0];
        int ciudad = 0;
        int dia = 0;
        int medicion = 0;
        for (int i = 0; i < temperaturas.length; i++) {
            for (int j = 0; j < temperaturas[i].length; j++) {
                for (int k = 0; k < temperaturas[i][j].length; k++) {
                    if (temperaturas[i][j][k] > maxima) {
                        maxima = temperaturas[i][j][k];
                        ciudad = i;
                        dia = j;
                        medicion = k;
                    }
                }
            }
        }
        System.out.println("TEMPERATURA MÁS ALTA DE LA SEMANA");
        System.out.println("Temperatura: " + maxima);
        System.out.println("Ciudad: " + (ciudad + 1));
        System.out.println("Día: " + (dia + 1));
        System.out.println("Medición: " + (medicion + 1));
    }
    public static void mediaTotal(double[][][] temperaturas) {
        double suma = 0;
        int contador = 0;
        for (int i = 0; i < temperaturas.length; i++) {
            for (int j = 0; j < temperaturas[i].length; j++) {
                for (int k = 0; k < temperaturas[i][j].length; k++) {
                    suma = suma + temperaturas[i][j][k];
                    contador++;
                }
            }
        }
        double media = suma / contador;
        System.out.println("MEDIA DE TODAS LAS CIUDADES DURANTE LA SEMANA: " + media);
    }
}