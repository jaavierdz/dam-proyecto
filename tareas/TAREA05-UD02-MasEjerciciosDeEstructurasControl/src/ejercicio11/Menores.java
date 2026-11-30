package ejercicio11;


import java.util.Scanner;

/**
 * lee tres numeros del teclado, si todos son menores a 10,
 * imprime en pantalla que todos son menores que 10
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 10/11/2026
 **/

public class Menores {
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

        if ( numero1 < 10 && numero2 < 10 && numero3 < 10 ) {
            System.out.println("Todos los numeros son menores que 10");
        }
        System.out.println("Bye!!!");
        System.out.println("""
                Y es que yo no quiero pasar por tu vida como las modas
                No se asuste señorita, nadie le ha hablado de boda
                Yo tan solo quiero ser las cuatro patas de tu cama
                Tu guerra todas las noches, tu tregua cada mañana
                Quiero ser tu medicina, tus silencios y tus gritos
                Tu ladrón, tu policía, tu jardín con enanitos
                Quiero ser la escoba que en tu vida barra la tristeza
                Quiero ser tu incertidumbre y sobre todo tu certeza
                
                Auditoria: Melendi
                """);
    }
}
