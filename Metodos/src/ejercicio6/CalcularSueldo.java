package ejercicio6;


import javier.Javier;

import java.util.Scanner;

/**
 * (Estructuras de control)
 * calcula el sueldo que le corresponde al trabajador que cobra
 * 40000 euros anueales. Preguntar antiguedad...
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 16/11/2026
 **/

public class CalcularSueldo {
    public static final int SUELDO = 40000;
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);

        int antiguedad;

        // zona de instrucciones
        System.out.print("Hola cual es tu antiguedad (en años): ");
        antiguedad = melendi.nextInt();
        melendi.close();

        if ( antiguedad >= 10 ) {
            System.out.println("Tu sueldo ahora es " + (SUELDO * 1.10));
        } else if ( antiguedad <= 10 && antiguedad >= 5 ) {
            System.out.println("Tu sueldo ahora es " + (SUELDO * 1.07));
        } else if (antiguedad == 4) {
            System.out.println("Tu sueldo ahora es " + (SUELDO * 1.05));
        } else if ( antiguedad <= 3 ) {
            System.out.println("Tu sueldo ahora es " + (SUELDO * 1.03));
        }

        System.out.println(Javier.getLetra(6));
        System.out.println("Bye!!!");
    }
}
