package ejercicio2;


import java.util.Scanner;

/**
 * Pide 10 valores, los suma y calcula el promedio
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 08/11/2026
 **/

public class SumaYPromedio {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int contador = 0;
        int suma = 0;
        int valor = 0;

        // zona de instrucciones

        // para los 10 valores
        while ( contador < 10 ) {
            System.out.print("introduce el valor " + contador + ": ");
            System.out.println();
            valor = melendi.nextInt();
            suma += valor;
            contador++;
        }
        melendi.close();
        // para el promedio. Como el conexto de la variable suma es int, hay que pasarlo a double
        double promedio = (double) suma / 10;

        System.out.println("\nResultados:");
        System.out.println("suma = " + suma);
        System.out.println("promedio = " + promedio);

        System.out.println("Bye!!!");
        System.out.println("""
                Pastillas del freno, a toda pastilla
                Salpicadero
                Comienza mi pesadilla
                Muy pocos ceros en mi nomina ilegal
                Yo como he firmao un contrato no puedo parar parar
                Pa, pa, pastillas del freno, a toda pastilla
                Salpicadero
                Comienza mi pesadilla
                Muy pocos ceros en mi nomina ilegal
                Yo como he firmao un contrato no puedo parar, parar
                Parar, parar
                Parar, parar
                
                Auditoria: Estopa
                """);
    }
}
