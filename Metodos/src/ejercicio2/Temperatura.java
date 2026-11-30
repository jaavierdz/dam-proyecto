package ejercicio2;


/**
 * parecido al de otra tarea pero esta vez con metodos separados
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 14/11/2026
 **/

public class Temperatura {


    // muestra la tabla de equivalencias entre grados Celsius
    // y Fahrenheit para los valores de 10 a 100, de 10 en 10
    public static void main(String[] args) {
        // zona de datos
        final int INICIO = 10;
        final int FIN = 100;
        final int PASO = 10;

        // zona de instrucciones
        System.out.println("   ºC   ->    ºF   |    ºF   ->    ºC");
        System.out.println("-------------------+-------------------");

        for (int grados = INICIO; grados <= FIN; grados += PASO) {
            System.out.printf("%6d   -> %6.1f   | %6d   -> %6.1f%n",
                    grados, celsiusAFahrenheit(grados),
                    grados, fahrenheitACelsius(grados));
        }

        System.out.println("Bye!!!");
    }

    /**
     * transforma grados Celsius a grados Fahrenheit
     *
     * @param celsius temperatura en grados Celsius
     * @return temperatura en grados Fahrenheit
     */
    public static double celsiusAFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    /**
     * transforma grados Fahrenheit a grados Celsius
     *
     * @param fahrenheit temperatura en grados Fahrenheit
     * @return temperatura en grados Celsius
     */
    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}
