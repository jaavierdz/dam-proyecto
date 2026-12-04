package poo;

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

    public int getContadorObjetos() { return contadorObjetos; }

}
