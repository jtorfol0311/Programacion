public class VectorEmpleados {
    public static void main(String[] args){
        String[] empleados = {
        "Juan", "Pedro", "Antonio", "María", "Laura",
        "Carlos", "Ana", "Miguel", "Lucía", "David",
        "Pablo", "Elena", "Javier", "Marta", "Sergio",
        "Carmen", "Daniel", "Sara", "Manuel", "Paula",
        "Alejandro", "Irene", "Francisco", "Claudia", "Adrián",
        "Rocío", "Álvaro", "Nuria", "Diego", "Cristina"
        };
        int[] horasTrabajadas = {
        160, 175, 150, 180, 165, 170, 155, 190, 160, 175,
        180, 165, 170, 150, 185, 160, 175, 155, 180, 165,
        170, 190, 160, 175, 150, 180, 165, 170, 155, 185
        };
        int[] pago = new int[empleados.length];
        PagoPorHora(empleados, horasTrabajadas, pago);
    }
    public static void PagoPorHora(String[] empleados, int[] horasTrabajadas, int[] pago){
        for(int i = 0; i < horasTrabajadas.length; i++){
            pago[i] = horasTrabajadas[i] * 20;
            System.out.println(empleados[i] + " cobra " + pago[i]);
        }
    }
}