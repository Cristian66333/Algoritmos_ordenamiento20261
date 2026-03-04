import java.util.Arrays;
import java.util.Scanner;

public class Metodos {

    static void main() {
        Scanner sc = new Scanner(System.in);

        //double x = sc.nextDouble();

        int[] numeros = {1,2,3,4,5};

        System.out.println(Arrays.toString(numeros));
        multiplicarVector(numeros);
        System.out.println(Arrays.toString(numeros));

        int numero = 5;
        System.out.println(numero);
        multiplicarNumero(numero);
        System.out.println(numero);

    }

    public static double factorial(int n){
        double calculoFactorial = 1;

        for (int i = 1; i <= n; i++) {
            calculoFactorial *= i;
        }

        return calculoFactorial;
    }

    public static void multiplicarVector(int[] vector){
        for (int i = 0; i < vector.length; i++) {
            vector[i] = vector[i] * 2;
        }
    }

    public static void multiplicarNumero(int numero){
        numero = numero*2;
    }
}
