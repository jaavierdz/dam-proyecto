package ejercicio1;


import java.util.Scanner;

/**
 * dados tres numeros leidos por teclado, muestra el numero
 * mayor y menor con dos metodos
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 14/11/2026
 **/

public class MayorMenor {

    /**
     * llama a los dos metodos y
     * pide la entrada de teclado
     */
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int num1, num2, num3;

        // zona de instrucciones
        System.out.print("Hola introduce el primer numero: ");
        num1 = melendi.nextInt();

        System.out.print("Hola introduce el segundo numero: ");
        num2 = melendi.nextInt();

        System.out.print("Hola introduce el tercer numero: ");
        num3 = melendi.nextInt();

        System.out.println("El numero mayor es: " + esMayor(num1, num2, num3));
        System.out.println("El numero menor es: " + esMenor(num1, num2, num3));
        System.out.println("Bye!!!");
        System.out.println("""
                Y puse tus recuerdos a remojo
                Y flotan porque el agua está salada
                Salada porque brotan de mis ojos
                Lágrimas desordenadas
                No pienses que estoy loco por vivir a mi manera
                Voy a pasarme todo el día bebiendo y por la noche
                Pegado a una botella
                
                Auditoria: Melendi
                """);
    }

    /**
     * calcula el mayor de tres numeros
     *
     * @param num1 primer numero
     * @param num2 segundo numero
     * @param num3 tercer numero
     * @return el numero mayor de los tres
     */
    public static int esMayor(int num1, int num2, int num3) {
        int mayor;
        mayor = num1;

        if (num2 > mayor) {
            mayor = num2;
        }

        if (num3 > mayor) {
            mayor = num3;
        }

        return mayor;
    }

    /**
     * Calcula el menor de tres números
     *
     * @param num1 primer número
     * @param num2 segundo número
     * @param num3 tercer número
     * @return el número menor de los tres
     */
    public static int esMenor(int num1, int num2, int num3) {
        int menor;
        menor = num1;

        if ( num2 < menor ) {
            menor = num2;
        }

        if ( num3 < menor ) {
            menor = num3;
        }
        return menor;
    }
}
