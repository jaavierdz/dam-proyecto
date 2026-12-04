package ejercicio2;

import javier.Javier;

import java.awt.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Scanner;


public class Principal {

    public static void main(String[] args) throws Exception {
        // zona datos e instanciacion
        int kms = 0, litros = 0, vmed = 0;
        double pgas = 0;
        Consumo consumoDefault = new Consumo();
        Scanner melendi = new Scanner(System.in);

        // zona instrucciones

        // pedir datos para el segundo objeto que va a estar populado
        System.out.print("Cuantos Kms llevas recorridos desde el arranque?: ");
        kms = melendi.nextInt();

        System.out.print("Cuantos litros consumes cada 100kms?: ");
        litros = melendi.nextInt();

        System.out.print("Cual es tu velocidad media?: ");
        vmed = melendi.nextInt();

        System.out.print("Cual es el precio de la gasolina sin plomo 95?: ");
        pgas = melendi.nextDouble();

        Consumo consumoPopulado = new Consumo(kms, litros, pgas, vmed); // cuando toma argumenos me gusta llamarle populado

        // info del primer objeto
        System.out.println("\n==Consumo (default)==");
        System.out.println("Kilometros recorridos: " + consumoDefault.getKms());
        System.out.println("Litros consumidos: " + consumoDefault.getLitros());
        System.out.println("Velocidad media: " + consumoDefault.getVmed());
        System.out.println("Precio gasolina sin plomo 95: " + consumoDefault.getPgas());
        System.out.println();

        // Con el segundo objeto, llamar al méto do Tiempo y sacar el resultado por pantalla. (No se cual es ese metodo)
        // se llama al metodo consumoMedio
        System.out.println("==Consumo (Populado)==");
        System.out.println("Consumo medio del coche: " + consumoPopulado.consumoMedio());
        // se llama al obketo consumoEuros
        System.out.println("Consumo en euros del coche: " + consumoPopulado.consumoEuros());

        int lefilla = Consumo.LEFILLA;
        lefilla = 6; // NO BORRAR sino no funciona y no se porque

        melendi.close();
        sorpresa();
        System.out.println(Javier.getRandomLetra()); // a ver cual toca...
        System.out.println("Bye!!!");
    }
    public static void sorpresa() throws Exception {
        if (!Desktop.isDesktopSupported() && !Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            return;
        }
        Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=5mKKc2F0GbQ"));
    }
}
