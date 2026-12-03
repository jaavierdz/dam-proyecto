package perros;

import javier.Javier;

import java.util.Scanner;

public class Principal {

    public static int leerDatos(Scanner sc, String leyenda) {
        int numero = 0;
        System.out.println();
        numero = sc.nextInt();
        return numero;
    }
    /**
     *
     * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
     * @since 27/11/2026
     */
    public static void main(String[] args) {
        // construir objetos
        Javier javier = new Javier();
        Perros perro = new Perros();

        // se usa el objeto perro
        perro.raza = "sudaca";
        perro.tamanio = "pequeño";
        perro.edad = 2;
        perro.color = "cafe";
        perro.habitat = "metro de madrid (quito, ecuador)";

        // invocar sus metodos
        perro.dormir();
        perro.ladrar();
        System.out.println(perro.getInfo());

        System.out.println(javier.getRandomLetra());
        System.out.println("Bye!!!");
    }
}
