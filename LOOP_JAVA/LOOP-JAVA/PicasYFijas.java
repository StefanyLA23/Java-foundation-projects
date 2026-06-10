import java.util.Scanner;

public class PicasYFijas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int secreto = 6382;
        int intentos = 0;
        boolean gano = false;

        System.out.println("=== JUEGO DE PICAS Y FIJAS ===");
        System.out.println("Adivina el número de 4 dígitos");
        System.out.println();

        while (!gano) {
            intentos++;
            System.out.print("Intento " + intentos + ": ");
            int intento = sc.nextInt();

            if (intento < 1000 || intento > 9999) {
                System.out.println("Por favor ingresa un número de 4 dígitos (entre 1000 y 9999).");
                intentos--;
                continue;
            }

            int fijas = 0;
            int picas = 0;

            int s1 = secreto / 1000;
            int s2 = (secreto / 100) % 10;
            int s3 = (secreto / 10) % 10;
            int s4 = secreto % 10;

            int i1 = intento / 1000;
            int i2 = (intento / 100) % 10;
            int i3 = (intento / 10) % 10;
            int i4 = intento % 10;

            if (i1 == s1) fijas++;
            if (i2 == s2) fijas++;
            if (i3 == s3) fijas++;
            if (i4 == s4) fijas++;

            if (i1 != s1 && (i1 == s2 || i1 == s3 || i1 == s4)) picas++;
            if (i2 != s2 && (i2 == s1 || i2 == s3 || i2 == s4)) picas++;
            if (i3 != s3 && (i3 == s1 || i3 == s2 || i3 == s4)) picas++;
            if (i4 != s4 && (i4 == s1 || i4 == s2 || i4 == s3)) picas++;

            System.out.println("Resultado: " + picas + " Picas, " + fijas + " Fijas");

            if (fijas == 4) {
                gano = true;
                System.out.println("¡GANASTE! El número era " + secreto);
                System.out.println("Lo lograste en " + intentos + " intentos");
            }
        }

        sc.close();
    }
}