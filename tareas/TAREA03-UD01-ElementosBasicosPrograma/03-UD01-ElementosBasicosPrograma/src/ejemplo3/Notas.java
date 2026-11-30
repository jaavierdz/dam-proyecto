package ejemplo3;

/**
 * Desc: calcular promedios y dar una respuesta por pantalla dependiendo de la media
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 23 oct 2026
 **/

public class Notas {
    public static void main(String[] args) {
        // zona de datos
        int nota1 = 0, nota2 = 0, nota3 = 0;
        int promedio = 0;

        //zona instruccionesr
        nota1 = 7;
        nota2 = 9;
        nota3 = 5;

        // obtenemos promedio
        promedio = (nota1+nota2+nota3) / 3;
        System.out.println("notas: " + nota1 + ", " + nota2 + " y " + nota3
                + " . El promedio es: " + promedio);

        // en funcion de la nota promedio mostraremos un mensaje u otro
        if ( promedio >= 7 ) {
            System.out.println("Promociona");
        } else if ( promedio <= 4 && promedio < 7) {
            System.out.println("Regular");
        } else if ( promedio < 4 ) {
            System.out.println("Estas reprobado compadre sergei");
        }
        System.out.println("Bye!!!");
    }
}
