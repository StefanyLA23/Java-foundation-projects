import java.util.Scanner;

public class Insercion {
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

        for (int i = 1; i < n; i++) {
            int clave_ins = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > clave_ins) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = clave_ins;
        }

        System.out.print("Arreglo ordenado: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.print("Ingrese el número a buscar: ");
        int clave = sc.nextInt();

        int inicio = 0;
        int fin = n - 1;
        int resultado = -1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            if (arr[medio] == clave) {
                resultado = medio;
                break;
            } else if (arr[medio] < clave) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        if (resultado != -1) {
            System.out.println("Elemento " + clave + " encontrado en la posición: " + resultado);
        } else {
            System.out.println("Elemento no encontrado");
        }
    }
}