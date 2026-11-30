package ejercicio4;


import java.util.Scanner;

/**
 * calculadora con menu para sumar, restar, multiplicar,
 * dividir y elevar al cuadrado, cada operacion en su propio metodo
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 14/11/2026
 **/

public class Calculadora {

    // scanner compartido por todos los metodos de la clase
    static Scanner melendi = new Scanner(System.in);

    // muestra el menu y ejecuta la operacion elegida hasta que se pulse salir
    public static void main(String[] args) {
        // zona de datos
        int opcion;
        double a, b;

        // zona de instrucciones
        do {
            mostrarMenu();
            opcion = (int) leerNumero("Opcion: ");

            switch (opcion) {
                case 1:
                    a = leerNumero("Primer numero: ");
                    b = leerNumero("Segundo numero: ");
                    System.out.println("Resultado: " + sumar(a, b));
                    break;
                case 2:
                    a = leerNumero("Primer numero: ");
                    b = leerNumero("Segundo numero: ");
                    System.out.println("Resultado: " + restar(a, b));
                    break;
                case 3:
                    a = leerNumero("Primer numero: ");
                    b = leerNumero("Segundo numero: ");
                    System.out.println("Resultado: " + multiplicar(a, b));
                    break;
                case 4:
                    a = leerNumero("Dividendo: ");
                    b = leerNumero("Divisor: ");
                    if (b == 0) {
                        System.out.println("No se puede dividir entre 0");
                    } else {
                        System.out.println("Resultado: " + dividir(a, b));
                    }
                    break;
                case 5:
                    a = leerNumero("Numero: ");
                    System.out.println("Resultado: " + cuadrado(a));
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
            System.out.println();
        } while (opcion != 6);

        System.out.println("Bye!!!");
    }

    /**
     * muestra las opciones del menu por pantalla
     */
    public static void mostrarMenu() {
        System.out.println("Selecciona una de las siguientes opciones:");
        System.out.println("1 Sumar");
        System.out.println("2 Restar");
        System.out.println("3 Multiplicar");
        System.out.println("4 Dividir");
        System.out.println("5 Cuadrado");
        System.out.println("6 Salir");
    }

    /**
     * muestra un mensaje y lee un numero por teclado
     *
     * @param mensaje texto que se muestra antes de leer
     * @return el numero leido
     */
    public static double leerNumero(String mensaje) {
        System.out.print(mensaje);
        return melendi.nextDouble();
    }

    /**
     * suma dos numeros
     *
     * @param a primer numero
     * @param b segundo numero
     * @return a + b
     */
    public static double sumar(double a, double b) {
        return a + b;
    }

    /**
     * resta dos numeros
     *
     * @param a primer numero
     * @param b segundo numero
     * @return a - b
     */
    public static double restar(double a, double b) {
        return a - b;
    }

    /**
     * multiplica dos numeros
     *
     * @param a primer numero
     * @param b segundo numero
     * @return a * b
     */
    public static double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * divide dos numeros (b no debe ser 0)
     *
     * @param a dividendo
     * @param b divisor
     * @return a / b
     */
    public static double dividir(double a, double b) {
        return a / b;
    }

    /**
     * calcula el cuadrado de un numero
     *
     * @param a numero
     * @return a * a
     */
    public static double cuadrado(double a) {
        return a * a;
    }
}
