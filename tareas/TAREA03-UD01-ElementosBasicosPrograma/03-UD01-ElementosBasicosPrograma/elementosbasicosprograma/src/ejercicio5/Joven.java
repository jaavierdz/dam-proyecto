package ejercicio5;

public class Joven {
    public static void main(String[] args) {
        // datos
        int edad = 45;
        int nivel_de_estudios = 3;
        int ingresos = 45000;

        // instrucciones
        boolean jasp = (edad <= 28 && nivel_de_estudios > 3 || edad < 30 && ingresos > 28000) ?  true : false;
        System.out.println("jasp = " + jasp);
    }
}