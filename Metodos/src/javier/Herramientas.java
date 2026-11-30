package javier;


/**
 * Clase con herramientas para que se me haga la vida mas facil uwu
 * <br>
 * LUISANA: Si alguna vez ves esta clase es porque se me ha escapado
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 16/11/2026
 **/

public class Herramientas {
    /**
     * Estos dos primeros metodos genericos son para no tener que escribir
     * to el peñazo de System.out.print/ln()
     */
    // acepta toodo tipo de datos (metodo generico)
    public static <T> void stdoutln(T mensaje) {
        System.out.println(mensaje);
    }
    // acepta toodo tipo de datos (metodo generico) pero este no pasa nueva linea
    // util por ejemplo antes de un scanner
    public static <T> void stdout(T mensaje) {
        System.out.print(mensaje);
    }
    // colores de consola
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MORADO = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";

    /**
     * sout pero con colores en consola
     * @param mensaje
     * @param color
     * @deprecated no funciona todavia
     */
    public static <T> void stdoutColor(T mensaje, String color) {
        System.out.println("\r" + color + " " + mensaje + RESET);
    }

    /**
     * pone un banner con el nombre de la tarea y mi correo
     * a lo copyright jajaja
     *
     * @param nombre El nombre de la tarea
     */
    public static void bannerTarea(String nombre) {
        stdoutln("=====[" + nombre + "]=====\nJavier Rodriguez-Alarcon <9602488@alumnos.ufv.es>");
    }

    /**
     * pues debug que te da el nombre de la varibale 
     * @param nombreVar
     * @param valor
     * @param <T>
     */
    public static <T> void debug(String nombreVar, T valor) {
        String tipo = (valor != null) ? valor.getClass().getSimpleName() : "null";
        stdoutln("\u001B[35m[DEBUG]\u001B[0m " + nombreVar + " = " + valor + " (" + tipo + ")");
    }



}
