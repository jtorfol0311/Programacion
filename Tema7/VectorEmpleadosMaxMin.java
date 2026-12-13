public class VectorEmpleadosMaxMin {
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
        }
        calculaMaxMin(pago, empleados);
    }
    public static void calculaMaxMin(int[] pago, String[] empleados) {
        int maximo = pago[0];
        int minimo = pago[0];
        int posMax = 0;
        int posMin = 0;
        for (int i = 1; i < pago.length; i++) {
            if (pago[i] > maximo) {
                maximo = pago[i];
                posMax = i;
            }
            if (pago[i] < minimo) {
                minimo = pago[i];
                posMin = i;
            }
        }
        System.out.println("El empleado que más cobra es " + empleados[posMax] + " con " + maximo + " euros.");
        System.out.println("El empleado que menos cobra es " + empleados[posMin] + " con " + minimo + " euros.");
    }
}