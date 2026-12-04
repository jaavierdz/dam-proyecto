package ejercicio1;

import javier.Javier;

public class Principal {

    /**
     * Crear varios objetos de la clase Coche con el constructor creado.
     * Para cada objeto, mostrar todos sus atributos por pantalla.
     *
     * @author Javier Rodríguez-Alarcón - <a href="mailto:9602488@alumnos.ufv.es">9602488@alumnos.ufv.es</a>
     * @since 27/11/2026
     */
    public static void main(String[] args) {

        // constructores de objetos
        Coche coche1 = new Coche("Ford", "SMax TDCi", 2008);
        Coche coche2 = new Coche("Renault", "Austral", 2026);

        // cosas del coche 1
        System.out.println("==Coche 1==");
        System.out.println("Marca: " + coche1.getMarca());
        System.out.println("Modelo: " + coche1.getModelo());
        System.out.println("Año construccion: " + coche1.getAnio());

        System.out.println();

        // cosas del coche 2
        System.out.println("==Coche 2==");
        System.out.println("Marca: " + coche2.getMarca());
        System.out.println("Modelo: " + coche2.getModelo());
        System.out.println("Año construccion: " + coche2.getAnio() + "\n");

        // aqui juego yo un poco ok
        coche1.acelerar();
        coche2.frenar();

        coche1.setAnio(2006);
        coche2.setMarca("BYD");

        System.out.println("\n"+ coche1.getAnio() +"\n");
        System.out.println(coche2.getMarca());

        boolean evaluarInstancia = coche1 instanceof Coche;
        if (evaluarInstancia) {
            System.out.println("Si, coche1 es instancia de la clase Coche (coche1 instanceof Coche)");
        }
        System.out.println(Javier.getRandomLetra());
        System.out.println("\nBye!!!");
    }
}
