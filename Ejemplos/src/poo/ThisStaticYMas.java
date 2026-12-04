package poo;

import java.awt.*;
import java.net.URI;
import java.util.Scanner;

public class ThisStaticYMas {

    private final Scanner MELENDI = new Scanner(System.in);
    public static int contadorObjetos = 0;

    public ThisStaticYMas() {
        contadorObjetos++;
    }

    public int tomarInt() {
        return MELENDI.nextInt();
    }

    public void cerrarStdIn() {
        MELENDI.close();
    }

    public static void opaYoViaceUnCorra() throws Exception {
        if (!Desktop.isDesktopSupported() && !Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) { return; }
        Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=5mKKc2F0GbQ"));
    }


    public int getContadorObjetos() { return contadorObjetos; }

}
