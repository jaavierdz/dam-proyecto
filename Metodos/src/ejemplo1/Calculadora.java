package ejemplo1;


import java.util.Scanner;

/**
 * Calculadora con operaciones de sumar, restar, multiplicar y dividir.
 * Cada operacion la hace un metodo ok?
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 12/11/2026
 */
public class Calculadora {

    // un poco ineficiente
    // mas facil return a+b;
    public static int sumar( int a, int b ) {
        int suma = 0;

        suma = a + b;

        return suma;
    }

    public static int restar( int a, int b ) {
        return a - b;
    }

    public static int multiplicar( int a, int b ) {
        return a * b;
    }

    public static int dividir( int a, int b ) {
        return a / b;
    }

    /**
     * menu que invoca a los metodos {@code multiplicar, dividir, sumar, restar}
     * Donde los valores a y b son tomados por el scanner
     * @since 12/11/2026
     * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
     */
    public static void main(String[] args) {
        int opcion = 0;
        Scanner melendi = new Scanner(System.in);

        do {
            System.out.println("Menú\n1- Sumar\n2- Restar\n3- Multiplicar\n4- Dividir\n5- Salir");
            opcion = melendi.nextInt();

            switch ( opcion ) {
                case 1:
                    System.out.println("Sumar dos numeros");
                    System.out.println(sumar(melendi.nextInt(), melendi.nextInt()));
                    break;
                case 2:
                    System.out.println("Restar dos numeros");
                    System.out.println(restar(melendi.nextInt(), melendi.nextInt()));
                    break;
                case 3:
                    System.out.println("Multiplicar dos numeros");
                    System.out.println(multiplicar(melendi.nextInt(), melendi.nextInt()));
                    break;
                case 4:
                    System.out.println("Dividir dos numeros");
                    System.out.println(dividir(melendi.nextInt(), melendi.nextInt()));
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while ( opcion != 5);


        System.out.println("Bye!!!");
        System.out.println("""
                Y puse tus recuerdos a remojo
                Y flotan porque el agua esta salada
                Salada porque brotan de mis oooooojos
                Lagrimas desordenadas
                No pienses que estoy loooco por vivir a mi manera
                Voy a pasarme todo el dia bebiendo y por la nocheeee
                Pegado a una botella
                
                Auditoria: Melendi
                """);
    }
}