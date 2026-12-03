package perros;

/**
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 27/11/2026
 */

public class Perros {

    String raza;
    int edad;
    String color;
    String tamanio;
    String habitat;
    

    public String whoLetTheDogsOut() {
        return "Who let the dogs out? woof woof woof";
    }

    public void dormir() {
        System.out.println("Zzzzzz.....\nZzzzzz......");
    }
    public void ladrar() {
        System.out.println("miau miau miaramiau");
    }

    public String getInfo() {
        return "Soy el perro de raza: " + raza + ", tamaño: " + tamanio + ", edad: " + edad + ", color: " + color + ", habitat: " + habitat;
    }

}
