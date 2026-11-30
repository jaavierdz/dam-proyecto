package ejercicio5;


import java.util.Scanner;

/**
 * calcula mediante un metodo la potencia de
 * un numero entero usando una estrategia recursiva
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 16/11/2026
 **/

public class Potencia {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int resultado;

        // zona de instrucciones
        System.out.print("Pon un numero como base: ");
        int base = melendi.nextInt();
        System.out.print("Pon un numero como exponente: ");
        int exponente = melendi.nextInt();
        melendi.close();

        resultado = potencia(base, exponente);
        System.out.println("resultado = " + resultado);
        System.out.println("Bye!!!");
        System.out.println();
    }

    /**
     * calcula un exponente usando una estrategia recursiva
     *
     * @param base la base que se toma desde stdin
     * @param exponente el exponente que se toma desde stdin
     * @return 1 si el exponente es 0 (porque toodo numero elevado a 0 es 1) o
     * {@code base * potencia( base, exponente - 1 )} si es distinto de 0

     */
    public static int potencia(int base, int exponente) {
        if ( exponente == 0 ) {
            return 1;
        }
        return base * potencia(base, exponente - 1);
    }
}
