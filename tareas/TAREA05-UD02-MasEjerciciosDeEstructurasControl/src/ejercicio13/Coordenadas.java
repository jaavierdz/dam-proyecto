package ejercicio13;


import java.util.Scanner;

/**
 * nose algo chungo de coordenadas
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 10/11/2026
 **/

public class Coordenadas {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);

        
        // zona de instrucciones
        System.out.print("Introduce la coordenada x: ");
        int x = melendi.nextInt();
        System.out.print("Introduce la coordenada y: ");
        int y = melendi.nextInt();

        if (x > 0 && y > 0) {
            System.out.println("El punto (" + x + ", " + y + ") se ubica en el 1.º Cuadrante.");
        } else if (x < 0 && y > 0) {
            System.out.println("El punto (" + x + ", " + y + ") se ubica en el 2.º Cuadrante.");
        } else if (x < 0 && y < 0) {
            System.out.println("El punto (" + x + ", " + y + ") se ubica en el 3.º Cuadrante.");
        } else if (x > 0 && y < 0) {
            System.out.println("El punto (" + x + ", " + y + ") se ubica en el 4.º Cuadrante.");
        } else if (x == 0 && y == 0) {
            System.out.println("El punto se ubica en el origen (0, 0).");
        } else if (x == 0) {
            System.out.println("El punto (" + x + ", " + y + ") se ubica sobre el eje Y.");
        } else {
            System.out.println("El punto (" + x + ", " + y + ") se ubica sobre el eje X.");
        }

        
        System.out.println("Bye!!!");
    }
}
