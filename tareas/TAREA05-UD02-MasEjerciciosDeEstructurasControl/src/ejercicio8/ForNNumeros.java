package ejercicio8;


import java.util.Scanner;

/**
 * usando un bucle {@code for}, lee n numeros enteros y calcula
 * la cantidad de valores mayores o iguales a 1000
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 09/11/2026
 **/

public class ForNNumeros {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int contador = 0;

        // zona de instrucciones
        System.out.print("Cuantos numeros (n) vas a poner: ");
        int n = melendi.nextInt();

        for ( int i = 1; i <= n; i++ ) {
            System.out.print("Pon el numero " + i + ": ");
            int numero = melendi.nextInt();

            if ( numero >= 1000 ) {
                contador++;
            }
        }
        melendi.close();
        System.out.println("contador = " + contador);

        System.out.println("Bye!!!");
        System.out.println("""
                Voy caminando por la vida (Ila)
                Sin pausa, pero sin prisa (Cha-cha-cha)
                Procurando no haser ruido, ve'tio' con una sonrisa
                Sin complejo' ni temore' canto rumba de colore'
                Y el llorar no me hase daño siempre y cuando tú no llore', ay
                (Ala) siempre y cuando tú no llore', ah-ay
                
                Auditoria: Melendi
                """);
    }
}
