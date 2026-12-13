import java.util.Scanner;

public class TresEnRaya {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tablero = new char[3][3];
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = '-';
            }
        }
        char jugador = 'X';
        boolean ganador = false;
        int movimientos = 0;
        int fila;
        int columna;
        while (ganador == false && movimientos < 9) {
            mostrarTablero(tablero);
            System.out.println("Turno del jugador " + jugador);
            System.out.println("Introduce la fila (0-2):");
            fila = sc.nextInt();
            System.out.println("Introduce la columna (0-2):");
            columna = sc.nextInt();
            if (fila >= 0 && fila < 3 && columna >= 0 && columna < 3
                    && tablero[fila][columna] == '-') {
                tablero[fila][columna] = jugador;
                movimientos++;
                if (comprobarGanador(tablero, jugador)) {
                    ganador = true;
                } else {
                    if (jugador == 'X') {
                        jugador = 'O';
                    } else {
                        jugador = 'X';
                    }
                }
            } else {
                System.out.println("Movimiento no válido. Inténtalo de nuevo.");
            }
        }
        mostrarTablero(tablero);
        if (ganador == true) {
            System.out.println("¡El jugador " + jugador + " ha ganado!");
        } else {
            System.out.println("¡Empate!");
        }
    }
    public static void mostrarTablero(char[][] tablero) {
        System.out.println("Tablero:");
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static boolean comprobarGanador(char[][] tablero, char jugador) {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == jugador && tablero[i][1] == jugador
                    && tablero[i][2] == jugador) {
                return true;
            }
        }
        for (int j = 0; j < 3; j++) {
            if (tablero[0][j] == jugador && tablero[1][j] == jugador
                    && tablero[2][j] == jugador) {
                return true;
            }
        }
        if (tablero[0][0] == jugador && tablero[1][1] == jugador
                && tablero[2][2] == jugador) {
            return true;
        }
        if (tablero[0][2] == jugador && tablero[1][1] == jugador
                && tablero[2][0] == jugador) {
            return true;
        }
        return false;
    }
}