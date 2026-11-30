package ejercicio1;

import java.util.Scanner;

public class NumeroIncremental {

    /**
     * Solicita la carga de un valor positivo
     * y nos muestre desde 1 hasta el valor ingresado de uno en uno
     *
     * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
     * @since 06/11/2026
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Por favor introduce un numero máximo: ");
        int numero = sc.nextInt();

        // sanity check
        if (numero <= 0) {
            System.out.println("El numero debe ser mayor que 0");
            return;
        }

        for (int i = 1; i <= numero; i++) {
            System.out.println(i);
        }

        System.out.println("Bye!!!");

    }
}
