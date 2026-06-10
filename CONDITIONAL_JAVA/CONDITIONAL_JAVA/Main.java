import java.util.Scanner;

/// Punto 1 - Validación de fecha



public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el día: ");
        int dia = sc.nextInt();

        System.out.print("Ingrese el mes: ");
        int mes = sc.nextInt();

        System.out.print("Ingrese el año: ");
        int anio = sc.nextInt();

        boolean bisiesto;
        if (anio % 400 == 0) {
            bisiesto = true;
        } else if (anio % 100 == 0) {
            bisiesto = false;
        } else if (anio % 4 == 0) {
            bisiesto = true;
        } else {
            bisiesto = false;
        }

        if (bisiesto) {
            System.out.println("El año es bisiesto");
        } else {
            System.out.println("El año no es bisiesto");
        }

        String nombreMes;
        int diasMes;

        switch (mes) {
            case 1:
                nombreMes = "enero";
                diasMes = 31;
                break;
            case 2:
                nombreMes = "febrero";
                if (bisiesto) {
                    diasMes = 29;
                } else {
                    diasMes = 28;
                }
                break;
            case 3:
                nombreMes = "marzo";
                diasMes = 31;
                break;
            case 4:
                nombreMes = "abril";
                diasMes = 30;
                break;
            case 5:
                nombreMes = "mayo";
                diasMes = 31;
                break;
            case 6:
                nombreMes = "junio";
                diasMes = 30;
                break;
            case 7:
                nombreMes = "julio";
                diasMes = 31;
                break;
            case 8:
                nombreMes = "agosto";
                diasMes = 31;
                break;
            case 9:
                nombreMes = "septiembre";
                diasMes = 30;
                break;
            case 10:
                nombreMes = "octubre";
                diasMes = 31;
                break;
            case 11:
                nombreMes = "noviembre";
                diasMes = 30;
                break;
            case 12:
                nombreMes = "diciembre";
                diasMes = 31;
                break;
            default:
                nombreMes = "desconocido";
                diasMes = 0;
        }

        System.out.println("El mes es " + nombreMes);
        System.out.println("El mes tiene " + diasMes + " días");

        if (mes >= 1 && mes <= 12 && dia >= 1 && dia <= diasMes) {
            System.out.println("La fecha es valida");
        } else {
            System.out.println("La fecha es invalida");
        }

        sc.close();
    }
}