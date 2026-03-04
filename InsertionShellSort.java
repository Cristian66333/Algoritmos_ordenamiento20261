import java.util.Arrays;

public class InsertionShellSort {

    static void main() {
        int[] datos = {8, 3, 5, 2, 9, 1};

        System.out.println("Arreglo sin ordenar:");
        System.out.println(Arrays.toString(datos));
        insertionSort(datos);
        System.out.println("Arreglo ordenado insertion:");
        System.out.println(Arrays.toString(datos));

        int[] datosDos = {8, 3, 5, 2, 9, 1};
        shellSort(datosDos);
        System.out.println("Arreglo ordenado shell:");
        System.out.println(Arrays.toString(datosDos));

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
