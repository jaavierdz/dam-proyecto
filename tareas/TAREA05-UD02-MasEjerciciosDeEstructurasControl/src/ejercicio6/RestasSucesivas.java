package ejercicio6;


import java.util.Scanner;

/**
 * lee dos numeros por teclado, los resta y comprueba si el resultado es negativo.
 * Si es asi, el programa finaliza, en caso contrario pide otro numero y lo resta
 * al resultado anterior, asi sucesivamente
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 09/11/2026
 **/

public class RestasSucesivas {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int resta = 0;

        // zona de instrucciones
        System.out.print("Pon un numero: ");
        int numero1 = melendi.nextInt();
        System.out.print("Pon otro numero: ");
        int numero2 = melendi.nextInt();

        resta = numero1 - numero2;

        while (resta > 0 ) {
            System.out.print("Pon otro numero: ");
            numero2 = melendi.nextInt();
            resta = resta - numero2;
        }
        melendi.close();

        System.out.println("Bye!!!");
        System.out.println("""
                ¿Cómo te atreves a volver (Oh-oh)
                A darle vida a lo que estaba muerto?
                La soledad me había tratado bien
                Y no eres quién para exigir derechos
                ¿Cómo te atreves a volver (Oh-oh)
                Y a tus cenizas convertir en fuego?
                Hoy mis mentiras veo caer
                Que no es verdad que te olvidé
                ¿Cómo te atreves a volver?
                
                Auditoria: Morat
                """);
    }
}
