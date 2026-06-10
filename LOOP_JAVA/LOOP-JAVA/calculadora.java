import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.print("Ingresa el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingresa el segundo número: ");
                double b = scanner.nextDouble();
                System.out.println("Resultado: " + a + " + " + b + " = " + (a + b));

            } else if (opcion == 2) {
                System.out.print("Ingresa el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingresa el segundo número: ");
                double b = scanner.nextDouble();
                System.out.println("Resultado: " + a + " - " + b + " = " + (a - b));

            } else if (opcion == 3) {
                System.out.print("Ingresa el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingresa el segundo número: ");
                double b = scanner.nextDouble();
                System.out.println("Resultado: " + a + " * " + b + " = " + (a * b));

            } else if (opcion == 4) {
                System.out.print("Ingresa el primer número: ");
                double a = scanner.nextDouble();
                System.out.print("Ingresa el segundo número: ");
                double b = scanner.nextDouble();
                if (b == 0) {
                    System.out.println("Error: No se puede dividir entre cero");
                } else {
                    System.out.println("Resultado: " + a + " / " + b + " = " + (a / b));
                }

            } else if (opcion == 5) {
                System.out.println("¡Hasta luego!");

            } else {
                System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }

        scanner.close();
    }
}