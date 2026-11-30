package ejercicio8;

public class BondiaMasia {

    /**
     * Desc: Bondia Masia te para la policia | Saludillos con condicionales
     *
     * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
     * @since 26 Oct 2026
     */
    public static void main(String[] args) {
        // zona de datos
        int hora = 10;


        // zona de instrucciones
        // si es menor o igual a 12 y es mayor que 0
        if (hora <= 12 && hora > 0) {
            System.out.println("Buenos días");
        } else if (hora > 12 && hora <= 21) {
            System.out.println("Buenas tardes");
        } else {
            System.out.println("Buenas noches");
        }
        System.out.println("Bye!!!");
    }
}
