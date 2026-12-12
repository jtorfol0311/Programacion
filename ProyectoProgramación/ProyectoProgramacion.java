import java.util.Scanner;

public class ProyectoProgramacion {
    public static void main(String[] args){
        // Se almacenan las preguntas, las posibles respuestas y las respuestas correctas.
        String[] preguntas = {"1. ¿En qué año ganó España su primer Mundial?", 
                              "2. ¿Cuántos jugadores tiene un equipo en el campo al comenzar un partido?", 
                              "3. ¿Qué selección ha ganado más Mundiales masculinos?", 
                              "4. ¿Qué equipo tiene más Champions League de la historia?", 
                              "5. ¿Cuánto dura un partido de fútbol reglamentario?", 
                              "6. ¿Qué equipo juega sus partidos en el Santiago Bernabéu?", 
                              "7. ¿Que jugador es el máximo goleador de la Champions League?", 
                              "8. ¿Cuántos puntos se consiguen por ganar un partido de Liga?", 
                              "9. ¿Qué selección es la actual campeona del mundo de fútbol?", 
                              "10. ¿Qué tarjeta supone la expulsión de un jugador?"};
        String[][] respuestas = {{"a) 1998", "b) 2006", "c) 2010", "d) 2012"},
                                {"a) 7", "b) 10", "c) 12", "d) 11"},
                                {"a) España", "b) Brasil", "c) Italia", "d) Alemania"},
                                {"a) Real Madrid", "b) Barcelona", "c) Milan", "d) Bayern"},
                                {"a) 60 ", "b) 90", "c) 45", "d) 120"},
                                {"a) Real Betis Balompie" ,"b) Barcelona", "c) Real Madrid", "d) Atletico de Madrid"},
                                {"a) Cristiano Ronaldo", "b) Ronaldo", "c) Lionel Messi", "d) Raul"},
                                {"a) 2", "b) 5", "c) 1", "d) 3"},
                                {"a) Argentina", "b) España", "c) Brasil", "d) Francia"},
                                {"a) Azul", "b) Naranja", "c) Roja", "d) Amarilla"},
                                };
        char[] respuestasCorrectas = {'c', 'd', 'b', 'a', 'b', 'c', 'a', 'd', 'b', 'c'};
        char[] respuestaUsuario = new char[preguntas.length];
        boolean[] partidaAnterior = {false};
        // Se llama al menú principal para iniciar el programa.
        mostrarMenu(preguntas, respuestas, respuestasCorrectas, respuestaUsuario, partidaAnterior);
    }
    // Muestra el menú principal y permite elegir qué acción realizar.
    public static void mostrarMenu(String[] preguntas, String[][] respuestas, char[] respuestasCorrectas, char[] respuestaUsuario, boolean[] partidaAnterior){
        int opcion;
        String continuar;
        Scanner sc = new Scanner(System.in);
        // El menú se repite hasta que el usuario elige salir.
        do {
            System.out.println("     Bienvenido al test de futbol");
            System.out.println("========================================");
            System.out.println("  Elige una de las siguientes opciones: ");
            System.out.println();
            System.out.println("1. Ver instrucciones");
            System.out.println("2. Comenzar test");
            System.out.println("3. Ver resultado de la partida anterior");
            System.out.println("4. Salir");
            opcion = sc.nextInt();
            System.out.println();
            // Se comprueba la opción seleccionada por el usuario.
            switch (opcion){
                // Muestra las instrucciones del juego.
                case 1:
                    mostrarInstrucciones();
                    System.out.println("Pulsa ENTER para continuar");
                    sc.nextLine();
                    continuar = sc.nextLine();
                    break;
                // Inicia una nueva partida.
                case 2:
                    comenzarTest(preguntas, respuestas, respuestasCorrectas, respuestaUsuario, partidaAnterior);
                    break;
                // Muestra el resultado de la partida anterior.
                case 3:
                    if(partidaAnterior[0]){
                        int aciertos = contarAciertos(respuestaUsuario, respuestasCorrectas);
                        mostrarResultado(aciertos, respuestasCorrectas);
                        System.out.println("Pulsa ENTER para continuar");
                        sc.nextLine();
                        continuar = sc.nextLine();
                    } else {
                        System.out.println("No se ha realizado ninguna partida anteriormente");
                    }
                    break;
                // Finaliza el programa.
                case 4:
                    System.out.println("Gracias por hacer el test, adios");
                    break;
                default:
                    System.out.println("Opción incorrecta, elige una opcion valida");
            }
        } while(opcion != 4);
    }
    // Explica al usuario las normas y el funcionamiento del test.
    public static void mostrarInstrucciones(){
        System.out.println("========== INSTRUCCIONES ==========");
        System.out.println("1. El test consta de 10 preguntas sobre fútbol.");
        System.out.println("2. Cada pregunta tiene 4 respuestas posibles (A, B, C y D).");
        System.out.println("3. Solo hay una respuesta correcta por pregunta.");
        System.out.println("4. Debes escribir la letra de la respuesta que consideres correcta.");
        System.out.println("5. Cada respuesta correcta suma 1 punto.");
        System.out.println("6. Al finalizar el test se mostrará tu puntuación.");
        System.out.println("7. Puedes consultar el resultado de tu última partida desde el menú.");
        System.out.println("===================================");
        System.out.println();
    }
    // Presenta las preguntas, recoge las respuestas y muestra el resultado final.
    public static void comenzarTest(String[] preguntas, String[][] respuestas, char[] respuestasCorrectas, char[] respuestaUsuario, boolean[] partidaAnterior){
        String letra;
        char respuesta;
        String continuar;
        Scanner sc = new Scanner(System.in);
        // Se recorren todas las preguntas del test.
        for(int i = 0; i < preguntas.length; i++){
            System.out.println(preguntas[i]);
            for(int j = 0; j < respuestas[i].length; j++){
                // Se muestran las cuatro opciones disponibles para cada pregunta.
                System.out.println(respuestas[i][j]);
            }
            System.out.println("respuesta: ");
            letra = sc.next();
            // Se comprueba que el usuario introduzca una respuesta válida.
            while(letra.length() != 1 || (letra.toLowerCase().charAt(0) != 'a' && letra.toLowerCase().charAt(0) != 'b' && letra.toLowerCase().charAt(0) != 'c' &&
                  letra.toLowerCase().charAt(0) != 'd')) {
                System.out.println("La respuesta introducida no es valida");
                System.out.println("Introduce una respuesta valida: ");
                letra = sc.next();
            }
            respuesta = letra.toLowerCase().charAt(0);
            // Se almacena la respuesta introducida por el usuario.
            respuestaUsuario[i] = respuesta;
        }
        partidaAnterior[0] = true;
        // Se calcula el número de respuestas correctas de la partida.
        int aciertos = contarAciertos(respuestaUsuario, respuestasCorrectas);
        mostrarResultado(aciertos, respuestasCorrectas);
        System.out.println("Pulsa ENTER para continuar");
        sc.nextLine();
        continuar = sc.nextLine();
    }
    // Compara las respuestas del usuario con las correctas y devuelve los aciertos.
    public static int contarAciertos(char[] respuestaUsuario, char[] respuestaCorrecta){
        int aciertos = 0;
        // Se recorren las respuestas para comprobar cuáles son correctas.
        for(int i = 0; i < respuestaCorrecta.length; i++){
            // Se comprueba si la respuesta del usuario coincide con la correcta.
            if(respuestaUsuario[i] == respuestaCorrecta[i]){
                aciertos++;
            }
        }
        return aciertos;
    }
    // Calcula y muestra el número de aciertos y fallos obtenidos en la partida.
    public static void mostrarResultado(int aciertos, char[] respuestaCorrecta){
        int fallos;
        // Se calculan los fallos restando los aciertos al total de preguntas.
        fallos = respuestaCorrecta.length - aciertos;
        System.out.println();
        System.out.println("Aciertos: " + aciertos);
        System.out.println("Fallos: " + fallos);
        System.out.println("Resultado obtenido: " + aciertos + "/10");
    }
}
