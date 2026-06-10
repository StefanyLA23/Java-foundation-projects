import java.util.Scanner;

public class java {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entero (1 - 3000): ");
        int numero = sc.nextInt();

        
        if (numero < 1 || numero > 3000) {
            System.out.println("Numero invalido");
        } else {

            
            int millares  = numero / 1000;
            int centenas  = (numero % 1000) / 100;
            int decenas   = (numero % 100) / 10;
            int unidades  = numero % 10;

            
            String parteMillares;
            switch (millares) {
                case 1:  parteMillares = "M";   break;
                case 2:  parteMillares = "MM";  break;
                case 3:  parteMillares = "MMM"; break;
                default: parteMillares = "";
            }

           
            String parteCentenas;
            switch (centenas) {
                case 1:  parteCentenas = "C";    break;
                case 2:  parteCentenas = "CC";   break;
                case 3:  parteCentenas = "CCC";  break;
                case 4:  parteCentenas = "CD";   break;
                case 5:  parteCentenas = "D";    break;
                case 6:  parteCentenas = "DC";   break;
                case 7:  parteCentenas = "DCC";  break;
                case 8:  parteCentenas = "DCCC"; break;
                case 9:  parteCentenas = "CM";   break;
                default: parteCentenas = "";
            }

            
            String parteDecenas;
            switch (decenas) {
                case 1:  parteDecenas = "X";    break;
                case 2:  parteDecenas = "XX";   break;
                case 3:  parteDecenas = "XXX";  break;
                case 4:  parteDecenas = "XL";   break;
                case 5:  parteDecenas = "L";    break;
                case 6:  parteDecenas = "LX";   break;
                case 7:  parteDecenas = "LXX";  break;
                case 8:  parteDecenas = "LXXX"; break;
                case 9:  parteDecenas = "XC";   break;
                default: parteDecenas = "";
            }

           
            String parteUnidades;
            switch (unidades) {
                case 1:  parteUnidades = "I";    break;
                case 2:  parteUnidades = "II";   break;
                case 3:  parteUnidades = "III";  break;
                case 4:  parteUnidades = "IV";   break;
                case 5:  parteUnidades = "V";    break;
                case 6:  parteUnidades = "VI";   break;
                case 7:  parteUnidades = "VII";  break;
                case 8:  parteUnidades = "VIII"; break;
                case 9:  parteUnidades = "IX";   break;
                default: parteUnidades = "";
            }

           
            String romano = parteMillares + parteCentenas + parteDecenas + parteUnidades;
            System.out.println(romano);
        }

        sc.close();
    }
}