package ejercicio4;


import java.util.Scanner;

/**
 * Solicita la carga de numeros por teclado, acaba la carga cuando se introduzca el valor 0 y se hace el promedio
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 08/11/2026
 **/

public class Promedios {
    public static void main(String[] args) {
        // Zona de datos
        Scanner melendi = new Scanner(System.in);
        int suma = 0;
        int cantidad = 0;
        int valor;

        // Zona de instrucciones
        System.out.print("Ingrese un número: ");
        valor = melendi.nextInt(); // ojo que puede tirar InputMismatchException si en vez de , se usa . como separador decimal

        // Bucle while que se ejecuta mientras el valor sea diferente de 0
        while (valor != 0) {
            suma += valor;
            cantidad++;

            System.out.print("Ingrese otro número (0 para terminar): ");
            valor = melendi.nextInt();
        }

        if (cantidad > 0) {
            double promedio = (double) suma / cantidad;

            System.out.println("Cantidad de números ingresados: " + cantidad);
            System.out.println("La suma total es: " + suma);
            System.out.println("El promedio es: " + promedio);
        } else {
            System.out.println("\nNo se ingresó ningún número para calcular el promedio.");
        }

        melendi.close();
        System.out.println("Bye!!!");
        System.out.println("""
                Con un porrito en la mano yo me lo lío
                Con esa raya de coca que me he metío', ¡farlopa!
                He tirao' más de mil tirones, no me ha' cogío'
                El 091 pa' ti, pa' mí ya es pan comío'
                
                Auditoria: Rumba popular
                """);
    }
}
