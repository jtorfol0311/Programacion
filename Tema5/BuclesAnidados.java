import java.util.Scanner;

public class BuclesAnidados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int M, N;
        int divisores;
        System.out.println("Introduce el número M:");
        M = sc.nextInt();
        System.out.println("Introduce el número N:");
        N = sc.nextInt();
        for (int i = M; i <= N; i++) {
            divisores = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    divisores++;
                }
            }
            if (divisores == 2) {
                System.out.println(i);
            }
        }
    }
}
