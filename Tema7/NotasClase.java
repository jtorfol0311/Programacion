import java.util.Scanner;

public class NotasClase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombre = {
            "Juan", "Pedro", "Antonio", "Maria", "Laura",
            "Carlos", "Ana", "Miguel", "Lucia", "David",
            "Pablo", "Elena", "Javier", "Marta", "Sergio",
            "Carmen", "Daniel", "Sara", "Manuel", "Paula"
        };
        double[] nota = {
            7.5, 4.2, 8.5, 6.0, 3.5,
            9.2, 5.5, 2.8, 7.0, 6.5,
            4.8, 8.0, 3.2, 9.5, 5.0,
            6.8, 2.5, 7.8, 4.0, 8.8
        };
        int opcion;
        do {
            System.out.println("\n--- MENU DE NOTAS ---");
            System.out.println("1. Buscar alumno");
            System.out.println("2. Modificar nota");
            System.out.println("3. Media de todas las notas");
            System.out.println("4. Media de notas menores de 5");
            System.out.println("5. Alumno con mejor nota");
            System.out.println("6. Alumno con peor nota");
            System.out.println("7. Salir");
            System.out.println("Elige una opcion:");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    buscarAlumno(nombre, nota, sc);
                    break;
                case 2:
                    modificarNota(nombre, nota, sc);
                    break;
                case 3:
                    mediaNotas(nota);
                    break;
                case 4:
                    mediaSuspensos(nota);
                    break;
                case 5:
                    mejorNota(nombre, nota);
                    break;
                case 6:
                    peorNota(nombre, nota);
                    break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 7);
    }
    public static void buscarAlumno(String[] nombre, double[] nota, Scanner sc) {
        System.out.println("Introduce el nombre del alumno:");
        String buscar = sc.nextLine();
        for (int i = 0; i < nombre.length; i++) {
            if (nombre[i].equalsIgnoreCase(buscar)) {
                System.out.println("Nombre: " + nombre[i]);
                System.out.println("Nota: " + nota[i]);
                return;
            }
        }
        System.out.println("Alumno no encontrado.");
    }
    public static void modificarNota(String[] nombre, double[] nota, Scanner sc) {
        System.out.println("Introduce el nombre del alumno:");
        String buscar = sc.nextLine();
        for (int i = 0; i < nombre.length; i++) {
            if (nombre[i].equalsIgnoreCase(buscar)) {
                System.out.println("Introduce la nueva nota:");
                nota[i] = sc.nextDouble();
                System.out.println("Nota modificada correctamente.");
                return;
            }
        }
        System.out.println("Alumno no encontrado.");
    }
    public static void mediaNotas(double[] nota) {
        double suma = 0;
        for (int i = 0; i < nota.length; i++) {
            suma = suma + nota[i];
        }
        double media = suma / nota.length;
        System.out.println("La media de la clase es: " + media);
    }
    public static void mediaSuspensos(double[] nota) {
        double suma = 0;
        int cantidad = 0;
        for (int i = 0; i < nota.length; i++) {
            if (nota[i] < 5) {
                suma = suma + nota[i];
                cantidad++;
            }
        }
        if (cantidad > 0) {
            double media = suma / cantidad;
            System.out.println("La media de los suspensos es: " + media);
        } else {
            System.out.println("No hay notas menores de 5.");
        }
    }
    public static void mejorNota(String[] nombre, double[] nota) {
        double maximo = nota[0];
        int posicion = 0;
        for (int i = 1; i < nota.length; i++) {
            if (nota[i] > maximo) {
                maximo = nota[i];
                posicion = i;
            }
        }
        System.out.println("El alumno con mejor nota es: " + nombre[posicion]);
        System.out.println("Su nota es: " + maximo);
    }
    public static void peorNota(String[] nombre, double[] nota) {
        double minimo = nota[0];
        int posicion = 0;
        for (int i = 1; i < nota.length; i++) {
            if (nota[i] < minimo) {
                minimo = nota[i];
                posicion = i;
            }
        }
        System.out.println("El alumno con peor nota es: " + nombre[posicion]);
        System.out.println("Su nota es: " + minimo);
    }
}