package ejercicio5;


import java.util.Scanner;

/**
 * Segun entrada de teclado (toma n piezas), informa de cuales piezas pesan entre
 * 9,8 y 10,2 kg; cuales pesan mas de 10,2 y cuantas menos de 9,8; y la cantidad de
 * piezas procesadas
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 08/11/2026
 **/

public class PesoPiezas {

    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        double peso = 0.0;
        int piezasRango = 0;
        int piezasMayores = 0;
        int piezasMenores = 0;
        int totalPiezas = 0;

        // zona de instrucciones

        System.out.print("Peso de la pieza: ");
        peso = melendi.nextDouble(); // ojo que puede tirar InputMismatchException si en vez de , se usa . como separador decimal

        while ( peso != 0 ) {
            if ( peso > 0 ) {
                if ( peso >= 9.8 && peso <= 10.2 ) {
                    piezasRango++;
                } else if ( peso > 10.2 ) {
                    piezasMayores++;
                } else {
                    piezasMenores++;
                }
                totalPiezas++;
            } else {
                System.out.println("El peso no puede ser negativo");
            }
            System.out.println("Peso de la siguiente pieza: ");
            peso = melendi.nextDouble();
        }

        System.out.println("Bye!!!");
        System.out.println("""
                No voy a sentirme mal
                Si algo no me sale bien
                He aprendido a derrapar
                Y a chocar con la pared
                Que la vida se nos va
                Como el humo de ese tren
                Como un beso en un portal
                Antes de que cuente diez
                
                Auditoria: Fito y Fitipaldis
                """);
    }
}
