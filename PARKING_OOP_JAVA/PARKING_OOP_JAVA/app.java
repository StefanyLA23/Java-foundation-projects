import java.util.Scanner;

public class app {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("   SISTEMA DE GESTIÓN DE PARQUEADERO");
        System.out.println("======================================");

        System.out.print("Ingrese el nombre del parqueadero: ");
        String nombre = sc.nextLine();

        System.out.println("\nBienvenido al parqueadero: " + nombre);
        System.out.println("--------------------------------------");

        //Validacion de capacidad de celdas > 0
        int capacidad;
        do {
            System.out.print("Capacidad (celdas de carro): ");
            capacidad = sc.nextInt();

            if (capacidad <= 0) {
                System.out.println("La capacidad debe ser mayor que cero.");
            }

        } while (capacidad <= 0);
        sc.nextLine();

        parqueadero parqueadero = new parqueadero(nombre, capacidad);

        
        int cantEntradas;

        do {
            System.out.print("\n¿Cuantos vehiculos van a ingresar? ");
            cantEntradas = sc.nextInt();

            if (cantEntradas <= 0) {
                System.out.println("Debe ingresar al menos 1 vehiculo.");
            }

        } while (cantEntradas <= 0);

        sc.nextLine();

        for (int i = 1; i <= cantEntradas; i++) {
            System.out.println("\n-- Vehiculo " + i + " --");

            System.out.print("Placa: ");
            String placa = sc.nextLine().trim();

            System.out.print("Tipo (1=Carro, 2=Moto): ");
            int tipo = sc.nextInt();

            int hora;
            do {
                System.out.print("Hora de entrada (0-23): ");
                hora = sc.nextInt();

                if (hora < 0 || hora > 23) {
                    System.out.println("Hora invalida.");
                }

            } while (hora < 0 || hora > 23);

          
            int min;
            do {
                System.out.print("Minuto (0-59): ");
                min = sc.nextInt();

                if (min < 0 || min > 59) {
                    System.out.println("Minuto invalido.");
                }

            } while (min < 0 || min > 59);

            sc.nextLine();

            try {
                parqueadero.registrarEntrada(placa, tipo, hora, min);
            } catch (IllegalArgumentException e) {
                System.out.println("Error en los datos: " + e.getMessage());
                i--;
            }
        }

        System.out.println();
        parqueadero.mostrarVehiculos();

        
        int cantSalidas;
        do {
            System.out.print("\n¿Cuantos vehiculos van a salir? ");
            cantSalidas = sc.nextInt();

            if (cantSalidas <= 0) {
                System.out.println("Debe salir al menos 1 vehiculo.");
            }

        } while (cantSalidas <= 0);

        sc.nextLine();

        for (int i = 1; i <= cantSalidas; i++) {

            
            String placa;

            do {
                System.out.print("Placa: ");
                placa = sc.nextLine().trim();

                if (!parqueadero.existeVehiculo(placa)) {
                    System.out.println(" No existe un vehiculo con esa placa.");
                }

            } while (!parqueadero.existeVehiculo(placa));

            
            int hora;
            do {
                System.out.print("Hora de salida (0-23): ");
                hora = sc.nextInt();

                if (hora < 0 || hora > 23) {
                    System.out.println("Hora invalida.");
                }

            } while (hora < 0 || hora > 23);

            
            int min;
            do {
                System.out.print("Minuto (0-59): ");
                min = sc.nextInt();

                if (min < 0 || min > 59) {
                    System.out.println("Minuto invalido.");
                }

            } while (min < 0 || min > 59);

            sc.nextLine();

            System.out.println();
            parqueadero.registrarSalida(placa, hora, min);
            System.out.println();
        }

        parqueadero.mostrarEstadoFinal();

        sc.close();
    }
}