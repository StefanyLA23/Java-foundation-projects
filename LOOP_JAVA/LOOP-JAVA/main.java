import java.util.Scanner;

public class main {

    

    static boolean esBinario(String s) {
        if (s == null || s.length() == 0) return false;
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c != '0' && c != '1') return false;
            i++;
        }
        return true;
    }

    static boolean esHexadecimal(String s) {
        if (s == null || s.length() == 0) return false;
        String hex = s.toUpperCase();
        int i = 0;
        while (i < hex.length()) {
            char c = hex.charAt(i);
            boolean esDigito  = (c >= '0' && c <= '9');
            boolean esLetra   = (c >= 'A' && c <= 'F');
            if (!esDigito && !esLetra) return false;
            i++;
        }
        return true;
    }

    static boolean esDecimalPositivo(String s) {
        if (s == null || s.length() == 0) return false;
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return false;
            i++;
        }
        return true;
    }

  

    static String decimalABinario(int n) {
        if (n == 0) return "0";
        String resultado = "";
        while (n > 0) {
            int residuo = n % 2;
            resultado = residuo + resultado;   // prepend
            n = n / 2;
        }
        return resultado;
    }


    static String decimalAHexadecimal(int n) {
        if (n == 0) return "0";
        String resultado = "";
        while (n > 0) {
            int residuo = n % 16;
            char c;
            if (residuo < 10) {
                c = (char) ('0' + residuo);
            } else {
                c = (char) ('A' + (residuo - 10));
            }
            resultado = c + resultado;      
            n = n / 16;
        }
        return resultado;
    }

  
    static int binarioADecimal(String s) {
        int resultado = 0;
        int potencia  = 1;
        int i = s.length() - 1;
        while (i >= 0) {
            int digito = s.charAt(i) - '0';
            resultado += digito * potencia;
            potencia  *= 2;
            i--;
        }
        return resultado;
    }


    static int hexadecimalADecimal(String s) {
        String hex = s.toUpperCase();
        int resultado = 0;
        int potencia  = 1;
        int i = hex.length() - 1;
        while (i >= 0) {
            char c = hex.charAt(i);
            int valor;
            if (c >= '0' && c <= '9') {
                valor = c - '0';
            } else {
                valor = c - 'A' + 10;
            }
            resultado += valor * potencia;
            potencia  *= 16;
            i--;
        }
        return resultado;
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {

            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║     CONVERSOR DE SISTEMAS NUMÉRICOS  ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Decimal     → Binario            ║");
            System.out.println("║  2. Decimal     → Hexadecimal        ║");
            System.out.println("║  3. Binario     → Decimal            ║");
            System.out.println("║  4. Binario     → Hexadecimal        ║");
            System.out.println("║  5. Hexadecimal → Decimal            ║");
            System.out.println("║  6. Hexadecimal → Binario            ║");
            System.out.println("║  7. Salir                            ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("  Elige una opción: ");

            String lineaOpcion = sc.nextLine().trim();

    
            if (!esDecimalPositivo(lineaOpcion) || lineaOpcion.length() == 0) {
                System.out.println("  ⚠  Opción inválida. Ingresa un número del 1 al 7.");
                continue;
            }
            opcion = Integer.parseInt(lineaOpcion);

            if (opcion == 7) {
                System.out.println("\n  ¡Hasta luego!\n");
                break;
            }

            if (opcion < 1 || opcion > 7) {
                System.out.println("  ⚠  Opción inválida. Ingresa un número del 1 al 7.");
                continue;
            }

            if (opcion == 1 || opcion == 2) {

                System.out.print("  Ingresa número decimal: ");
                String entrada = sc.nextLine().trim();

                if (!esDecimalPositivo(entrada)) {
                    System.out.println("  ⚠  Entrada inválida. Solo se permiten dígitos 0-9.");
                    continue;
                }

                int numero = Integer.parseInt(entrada);

                if (opcion == 1) {
                    String bin = decimalABinario(numero);
                    System.out.println("\n  " + numero + " (decimal) = " + bin + " (binario)");
                } else {
                    String hex = decimalAHexadecimal(numero);
                    System.out.println("\n  " + numero + " (decimal) = " + hex + " (hexadecimal)");
                }
            }

       
            else if (opcion == 3 || opcion == 4) {

                System.out.print("  Ingresa número binario: ");
                String entrada = sc.nextLine().trim();

                if (!esBinario(entrada)) {
                    System.out.println("  ⚠  Entrada inválida. Solo se permiten dígitos 0 y 1.");
                    continue;
                }

                int decimal = binarioADecimal(entrada);

                if (opcion == 3) {
                    System.out.println("\n  " + entrada + " (binario) = " + decimal + " (decimal)");
                } else {
                    // Binario → Decimal → Hexadecimal
                    String hex = decimalAHexadecimal(decimal);
                    System.out.println("\n  " + entrada + " (binario) = " + hex
                            + " (hexadecimal)  [decimal intermedio: " + decimal + "]");
                }
            }

        
            else if (opcion == 5 || opcion == 6) {

                System.out.print("  Ingresa número hexadecimal (0-9, A-F): ");
                String entrada = sc.nextLine().trim();

                if (!esHexadecimal(entrada)) {
                    System.out.println("  ⚠  Entrada inválida. Solo se permiten dígitos 0-9 y letras A-F.");
                    continue;
                }

                int decimal = hexadecimalADecimal(entrada);

                if (opcion == 5) {
                    System.out.println("\n  " + entrada.toUpperCase()
                            + " (hexadecimal) = " + decimal + " (decimal)");
                } else {
                    // Hexadecimal → Decimal → Binario
                    String bin = decimalABinario(decimal);
                    System.out.println("\n  " + entrada.toUpperCase()
                            + " (hexadecimal) = " + bin
                            + " (binario)  [decimal intermedio: " + decimal + "]");
                }
            }
        }

        sc.close();
    }
}