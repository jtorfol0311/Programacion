import java.util.Scanner;

public class EdificioInteligente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] luminosidad = new int[3][4][2];
        rellenarSensores(luminosidad, sc);
        mostrarPlantas(luminosidad);
        mediaHabitaciones(luminosidad);
        habitacionesPocaLuz(luminosidad);
        mediaEdificio(luminosidad);
    }
    public static void rellenarSensores(int[][][] luminosidad, Scanner sc) {
        for (int i = 0; i < luminosidad.length; i++) {
            System.out.println("PLANTA " + (i + 1));
            for (int j = 0; j < luminosidad[i].length; j++) {
                System.out.println("Habitación " + (j + 1));
                for (int k = 0; k < luminosidad[i][j].length; k++) {
                    int valor;
                    do {
                        System.out.println("Introduce la luminosidad del sensor "
                                + (k + 1) + " (0-100):");
                        valor = sc.nextInt();
                        if (valor < 0 || valor > 100) {
                            System.out.println("Valor incorrecto. Debe estar entre 0 y 100.");
                        }
                    } while (valor < 0 || valor > 100);
                    luminosidad[i][j][k] = valor;
                }
            }
        }
    }
    public static void mostrarPlantas(int[][][] luminosidad) {
        for (int i = 0; i < luminosidad.length; i++) {
            System.out.println("VALORES DE LA PLANTA " + (i + 1));
            for (int j = 0; j < luminosidad[i].length; j++) {
                System.out.print("Habitación " + (j + 1) + ": ");
                for (int k = 0; k < luminosidad[i][j].length; k++) {
                    System.out.print(luminosidad[i][j][k] + " ");
                }
                System.out.println();
            }
        }
    }
    public static void mediaHabitaciones(int[][][] luminosidad) {
        System.out.println("MEDIA DE LUMINOSIDAD DE CADA HABITACIÓN");
        for (int i = 0; i < luminosidad.length; i++) {
            for (int j = 0; j < luminosidad[i].length; j++) {
                int suma = 0;
                for (int k = 0; k < luminosidad[i][j].length; k++) {
                    suma = suma + luminosidad[i][j][k];
                }
                double media = suma / 2.0;
                System.out.println("Planta " + (i + 1)
                        + ", habitación " + (j + 1)
                        + ": " + media);
            }
        }
    }
    public static void habitacionesPocaLuz(int[][][] luminosidad) {
        System.out.println("HABITACIONES CON LUMINOSIDAD MEDIA INFERIOR A 30");
        for (int i = 0; i < luminosidad.length; i++) {
            for (int j = 0; j < luminosidad[i].length; j++) {
                int suma = 0;
                for (int k = 0; k < luminosidad[i][j].length; k++) {
                    suma = suma + luminosidad[i][j][k];
                }
                double media = suma / 2.0;
                if (media < 30) {
                    System.out.println("Planta " + (i + 1)
                            + ", habitación " + (j + 1)
                            + ": " + media);
                }
            }
        }
    }
    public static void mediaEdificio(int[][][] luminosidad) {
        int suma = 0;
        int contador = 0;
        for (int i = 0; i < luminosidad.length; i++) {
            for (int j = 0; j < luminosidad[i].length; j++) {
                for (int k = 0; k < luminosidad[i][j].length; k++) {
                    suma = suma + luminosidad[i][j][k];
                    contador++;
                }
            }
        }
        double media = (double) suma / contador;
        System.out.println("LUMINOSIDAD MEDIA DE TODO EL EDIFICIO: " + media);
    }
}