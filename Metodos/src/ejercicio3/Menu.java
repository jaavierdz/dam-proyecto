package ejercicio3;


import java.util.Scanner;

/**
 * menu con las opciones calcular hora, calcular mes,
 * par o impar y salir, to do hecho con metodos
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 14/11/2026
 **/

public class Menu {

    // scanner compartido por todos los metodos de la clase
    static Scanner melendi = new Scanner(System.in);

    // muestra el menu y ejecuta la opcion elegida hasta que se pulse salir
    public static void main(String[] args) {
        // zona de datos
        int opcion;
        int numero;

        // zona de instrucciones
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ");

            switch (opcion) {
                case 1:
                    numero = leerEntero("Introduce los segundos: ");
                    calcularHora(numero);
                    break;
                case 2:
                    numero = leerEntero("Introduce el numero del mes (1-12): ");
                    System.out.println("El mes es: " + calcularMes(numero));
                    break;
                case 3:
                    numero = leerEntero("Introduce un numero: ");
                    if (esPar(numero)) {
                        System.out.println(numero + " es par");
                    } else {
                        System.out.println(numero + " es impar");
                    }
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
            System.out.println();
        } while (opcion != 4);

        System.out.println("Bye!!!");
    }

    /**
     * muestra las opciones del menu por pantalla
     */
    public static void mostrarMenu() {
        System.out.println("===== MENU =====");
        System.out.println("1) Calcular hora");
        System.out.println("2) Calcular mes");
        System.out.println("3) Par o impar");
        System.out.println("4) Salir");
    }

    /**
     * muestra un mensaje y lee un numero entero por teclado
     *
     * @param mensaje texto que se muestra antes de leer
     * @return el numero leido
     */
    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        return melendi.nextInt();
    }

    /**
     * pasa una cantidad de segundos a horas, minutos y segundos
     * y lo muestra por pantalla
     *
     * @param tiempo cantidad total de segundos
     */
    public static void calcularHora(int tiempo) {
        // zona de datos
        int horas, minutos, segundos;

        // zona de instrucciones
        horas = tiempo / 3600;
        minutos = (tiempo % 3600) / 60;
        segundos = tiempo % 60;

        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundos);
    }

    /**
     * devuelve el nombre del mes que corresponde a un numero
     *
     * @param mes numero del mes, de 1 a 12
     * @return el nombre del mes o un aviso si el numero no es valido
     */
    public static String calcularMes(int mes) {
        // zona de datos
        String nombre;

        // zona de instrucciones
        switch (mes) {
            case 1:  nombre = "Enero";      break;
            case 2:  nombre = "Febrero";    break;
            case 3:  nombre = "Marzo";      break;
            case 4:  nombre = "Abril";      break;
            case 5:  nombre = "Mayo";       break;
            case 6:  nombre = "Junio";      break;
            case 7:  nombre = "Julio";      break;
            case 8:  nombre = "Agosto";     break;
            case 9:  nombre = "Septiembre"; break;
            case 10: nombre = "Octubre";    break;
            case 11: nombre = "Noviembre";  break;
            case 12: nombre = "Diciembre";  break;
            default: nombre = "mes no valido";
        }

        return nombre;
    }

    /**
     * indica si un numero es par
     *
     * @param numero numero a comprobar
     * @return true si es par, false si es impar
     */
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }
}
