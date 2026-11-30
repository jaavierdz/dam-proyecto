package ejercicio3;


import java.util.Scanner;

/**
 * Ingresar por teclado a un operador, la cantidad de piezas a procesar en el lote
 * y luego solicite por pieza la longitud del perfil de cada pieza;
 * sabiendo que la pieza cuya longitud esté comprendida en el rango de 1,20 y 1,30 son aptas.
 * Imprimir por pantalla la cantidad de piezas aptas que hay en el lote.
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 08/11/2026
 **/

public class LotesDeHierro {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int piezas = 0;
        int piezasAptas = 0;
        double longitud = 0.0;

        // zona de instrucciones
        while ( piezas != 0 ) {
            System.out.print("Cuantas piezas se van a procesar en el lote: ");
            piezas = melendi.nextInt();
        }

        for ( int i = 1; i <= piezas; i++ ) {
            System.out.print("Cual es la longitud del perfil de la pieza " + i + ": ");
            longitud = melendi.nextDouble();

            // verificar si esta entre 1.20 y 1.30
            if ( longitud >= 1.20 && longitud <= 1.30 ) {
                piezasAptas++;
            }
        }
        melendi.close();
        System.out.println("Resultados del lote");
        System.out.println("piezasAptas = " + piezasAptas);
        System.out.println("piezas = " + piezas);

        System.out.println("Bye!!!");
        System.out.println("""
                Siempre bebemos más cerveza de la que podemos tragar
                Vaya puta borrachera hemos cogido
                Ya no veo de cerca ni de lejos, no veo na de na de na
                Pero aún pienso, luego aún existo
                
                Auditoria: Estopa
                """);
    }
}
