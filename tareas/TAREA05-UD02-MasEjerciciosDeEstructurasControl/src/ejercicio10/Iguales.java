package ejercicio10;


import java.util.Scanner;

/**
 * toma 3 numeros por teclado, si son iguales se suma el primero con el segundo
 * se imprime la suma por pantalla y se multiplica por el tercero
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 09/11/2026
 **/

public class Iguales {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int numero1 = 0, numero2 = 0, numero3 = 0;
        boolean igualesDosTres;
        int suma = 0, multiplicacion = 0;

        // zona de instrucciones
        System.out.print("Introduce el primer numero: ");
        numero1 = melendi.nextInt();

        System.out.print("Introduce el segundo numero: ");
        numero2 = melendi.nextInt();

        System.out.print("Introduce el tercer numero: ");
        numero3 = melendi.nextInt();
        melendi.close();

        boolean igualesUnoDos = numero1 == numero2;

        if ( igualesUnoDos ) {
            igualesDosTres = numero2 == numero3;
            if ( igualesDosTres ) {
                suma = numero1 + numero2;
                multiplicacion = suma * numero3;
                System.out.println("suma = " + suma);
            }
        }

        System.out.println("Bye!!!");
        System.out.println("""
                Ya no tienes que cuidarme porque yo
                Siempre he sabido que tus besos matan
                Que tus promesas riman con dolor
                Que eres experta en robarle latidos a mi corazón
                Y tú nunca juraste que saldría ileso
                Ya no te atrevas a pedir perdón
                Yo te confieso que no me arrepiento
                Y aunque estoy sufriendo podría estar peor
                
                Auditoría: Morat, Juanes
                """);
    }
}
