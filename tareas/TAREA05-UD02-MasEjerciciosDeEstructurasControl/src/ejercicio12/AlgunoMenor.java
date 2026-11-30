package ejercicio12;


import java.util.Scanner;

/**
 * lo mismo que el ejercicio anterior, pero se cumple la condicion
 * si alguno de los numeros es menor a 10
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 10/11/2026
 **/

public class AlgunoMenor {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);

        // zona de instrucciones
        System.out.print("Pon el primer numero: ");
        int numero1 = melendi.nextInt();

        System.out.print("Pon el segundo numero: ");
        int numero2 = melendi.nextInt();

        System.out.print("Pon el tercer numero: ");
        int numero3 = melendi.nextInt();

        melendi.close();

        if ( numero1 < 10 || numero2 < 10 || numero3 < 10 ) {
            System.out.println("Alguno de los numeros es menor que 10");
        }

        System.out.println("Bye!!!");
    }
}
