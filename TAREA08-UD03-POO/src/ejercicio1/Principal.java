package ejercicio1;

import javier.Javier;

public class Principal {

    /**
     *
     * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
     * @since 27/11/2026
     */
    public static void main(String[] args) {

        // constructores de objetos
        Coche coche1 = new Coche("Ford", "SMax TDCi", 2008);
        Coche coche2 = new Coche("Renault", "Austral", 2026);
        Javier javier = new Javier();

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
        System.out.println("Año construccion: " + coche2.getAnio());

        System.out.println(javier.getRandomLetra());
        System.out.println("\nBye!!!");
    }
}
