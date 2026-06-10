import java.util.Scanner;

public class Seleccion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese N: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Arreglo original: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        double suma = 0;
        for (int i = 0; i < n; i++) {
            suma += arr[i];
        }

        for (int i = 0; i < n - 1; i++) {
            int posMax = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[posMax]) {
                    posMax = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[posMax];
            arr[posMax] = temp;
        }

        System.out.print("Arreglo ordenado: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Máximo: " + arr[0]);
        System.out.println("Mínimo: " + arr[n - 1]);
        System.out.printf("Promedio: %.2f%n", suma / n);
    }
}
