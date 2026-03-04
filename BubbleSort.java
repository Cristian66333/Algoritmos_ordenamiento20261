import java.util.Arrays;
import java.util.Random;

public class BubbleSort {

    static void main() {
        int[] numeros = new int[1000000];

        Random rand = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rand.nextInt(0,1000000000);
        }
        long inicio = 0;
        long fin = 0;
        //System.out.println(Arrays.toString(numeros));
        /*long inicio = System.currentTimeMillis();
        bubble(numeros.clone());
        //System.out.println(Arrays.toString(numeros));
        long fin = System.currentTimeMillis();
        System.out.println("El tiempo que tomo bubble: "+ (fin-inicio));*/

        /*inicio = System.currentTimeMillis();
        selection(numeros.clone());
        fin = System.currentTimeMillis();
        System.out.println("El tiempo que tomo selection: "+ (fin-inicio));*/

        /*inicio = System.currentTimeMillis();
        insertionSort(numeros.clone());
        fin = System.currentTimeMillis();
        System.out.println("El tiempo que tomo insertion: "+ (fin-inicio));*/

        inicio = System.currentTimeMillis();
        shellSort(numeros.clone());
        fin = System.currentTimeMillis();
        System.out.println("El tiempo que tomo shell: "+ (fin-inicio));
    }

    public static void bubble(String[] n){
        // 3,5,7,8,9,12
        for (int i = 0; i < n.length; i++) {
            for (int j = 1; j < n.length; j++) {
                if (n[j - 1].compareTo(n[j]) > 0) {
                    String aux = n[j-1];
                    n[j-1] = n[j];
                    n[j] = aux;
                }
            }
        }
    }

    public static void selection(int[] n ){
        // 1, 5, 7 ,9 ,12, 20
        for (int i = 0; i < n.length; i++) {
            for (int j = i; j < n.length; j++) {
                if (n[i] < n[j]) {
                    int aux = n[i];
                    n[i] = n[j];
                    n[j] = aux;
                }
            }
        }
        //System.out.println(Arrays.toString(n));
    }

    public static void insertionSort(int[] arreglo) {
        int n = arreglo.length;

        for (int i = 1; i < n; i++) {
            int clave = arreglo[i];
            int j = i - 1;

            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j = j - 1;
            }

            arreglo[j + 1] = clave;
        }
    }

    public static void shellSort(int[] arreglo) {
        int n = arreglo.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {
                int temp = arreglo[i];
                int j = i;

                while (j >= gap && arreglo[j - gap] > temp) {
                    arreglo[j] = arreglo[j - gap];
                    j -= gap;
                }

                arreglo[j] = temp;
            }
        }
    }

}
