package figurasGeometricas;

import java.util.Scanner;

public class Principal {


    public static void main(String[] args) {


        System.out.println("Bye!!!");
    }

    /**
     * Metodo que muestra un menu que permite invocar objetos
     * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
     * @since 04/12/2026
     */
    public void mostarMenu() {
        int opcion = 0;
        Scanner melendi = new Scanner(System.in);

        System.out.println("===[Instanciar objeto]===");
        System.out.println("1) Circulo");
        System.out.println("2) Rectangulo");
        System.out.println("3) TrianguloEquilatero");
        System.out.println("9) Salir");


    }
}
