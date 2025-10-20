import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int suma = 0;                 // suma de númeos
        int contador = 0;            // Ccontador de números que ingreso
        String respuesta = "sí";     // bucle

        while (!respuesta.equalsIgnoreCase("no")) {
            System.out.print("Ingresa un número: ");
            int numero = scanner.nextInt();
            suma += numero;
            contador++;


            scanner.nextLine();

            System.out.print("deseas ingresar otro número? (si/no): ");
            respuesta = scanner.nextLine();
        }

        // mostrar resultados
        System.out.println("\nLa suma total es: " + suma);
        System.out.println("Ingresaste " + contador + " números.");

        scanner.close();
    }
}
