package ejercicio7;


import java.util.Scanner;
import javier.Herramientas;
import javier.Javier;

/**
 * Desc:
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 16/11/2026
 **/

public class Rectangulo {


    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);


        // zona de instrucciones
        System.out.print("Introduce la altura: ");
        int altura = melendi.nextInt();

        System.out.print("Introduce el ancho: ");
        int ancho = melendi.nextInt();
        melendi.close();

        for ( int i = 1; i <= altura; i++ ) {
            for ( int j = 1; j <= ancho; j++ ) {
                if ( i == 1 || i == altura || j == ancho || j == 1 ) {
                    System.out.print("*");
                } else {
                    System.out.print("-");
                }
            }
            System.out.println();
        }

        System.out.println(Javier.getLetra(6));
        System.out.println("Bye!!!");
    }
}
