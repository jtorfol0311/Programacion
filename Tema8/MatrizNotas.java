import java.util.Scanner;

public class MatrizNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] notas = new double[5][4];
        rellenarNotas(notas, sc);
        mostrarNotas(notas);
        calcularMediaAlumnos(notas);
        calcularMediaAsignaturas(notas);
        mejorAlumno(notas);
    }
    public static void rellenarNotas(double[][] notas, Scanner sc) {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Introduce las notas del alumno " + (i + 1));
            for (int j = 0; j < notas[i].length; j++) {
                System.out.println("Nota de la asignatura " + (j + 1) + ":");
                notas[i][j] = sc.nextDouble();
            }
        }
    }
    public static void mostrarNotas(double[][] notas) {
        System.out.println("NOTAS DE LOS ALUMNOS");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Alumno " + (i + 1) + ": ");
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print(notas[i][j] + "  ");
            }
            System.out.println();
        }
    }
    public static void calcularMediaAlumnos(double[][] notas) {
        System.out.println("MEDIA DE CADA ALUMNO");
        for (int i = 0; i < notas.length; i++) {
            double suma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                suma = suma + notas[i][j];
            }
            double media = suma / 4;
            System.out.println("Alumno " + (i + 1) + ": " + media);
        }
    }
    public static void calcularMediaAsignaturas(double[][] notas) {
        System.out.println("MEDIA DE CADA ASIGNATURA");
        for (int j = 0; j < notas[0].length; j++) {
            double suma = 0;
            for (int i = 0; i < notas.length; i++) {
                suma = suma + notas[i][j];
            }
            double media = suma / 5;
            System.out.println("Asignatura " + (j + 1) + ": " + media);
        }
    }
    public static void mejorAlumno(double[][] notas) {
        double mejorMedia = 0;
        int mejorAlumno = 0;
        for (int i = 0; i < notas.length; i++) {
            double suma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                suma = suma + notas[i][j];
            }
            double media = suma / 4;
            if (media > mejorMedia) {
                mejorMedia = media;
                mejorAlumno = i;
            }
        }
        System.out.println("El alumno con mejor media es el alumno " + (mejorAlumno + 1));
        System.out.println("Su media es: " + mejorMedia);
    }
}