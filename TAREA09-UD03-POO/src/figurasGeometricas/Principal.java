package figurasGeometricas;

import java.util.Scanner;

/**
 * Clase principal para instanciar los objetos que se describen mas abajo
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 05/12/2026
 */
public class Principal {
    static final Scanner MELENDI = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarMenu();

        MELENDI.close();

        System.out.println("Objetos creados por clase:");
        System.out.println("Circulo: " + Circulo.contadorObjetos);
        System.out.println("Rectangulo: " + Rectangulo.contadorObjetos);
        System.out.println("TrianguloEquilatero: " + TrianguloEquilatero.contadorObjetos);

        System.out.println(Javier.getRandomLetra());
        System.out.println("Bye!!!");
    }

    /**
     * Metodo que muestra un menu que permite invocar objetos
     */
    public static void mostrarMenu() {
        int opcion = 0;


        System.out.println("===[Instanciar objeto]===");
        System.out.println("1) Circulo");
        System.out.println("2) Rectangulo");
        System.out.println("3) TrianguloEquilatero");
        System.out.println("9) Salir");
        System.out.println();
        System.out.print("Introduce una opcion: ");

        opcion = MELENDI.nextInt();

        switch(opcion) {
            case 1:
                construirCirculo();
                break;
            case 2:
                construirRectangulo();
                break;
            case 3:
                construirTriangulo();
                break;
            case 9:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println('"' + opcion + '"' + " No es una opcion valida");
                break;
        }


    }

    /**
     * Metodo que invoca la clase Circulo instanciando un objeto
     * con los datos que introduce el usuario y luego hace otro objeto sin datos del usuario
     */
    public static void construirCirculo() {
        int radio = 0;
        int diametro = 0;
        System.out.println("==[Circulo]==");
        System.out.print("Introduce el radio: ");
        radio = MELENDI.nextInt();
        System.out.print("Introduce el diametro: ");
        diametro = MELENDI.nextInt();

        Circulo circulo = new Circulo(diametro, radio);

        System.out.println("[Area del circulo]");
        System.out.println(circulo.calcularArea());

        System.out.println();

        System.out.println("[Perimetro del circulo]");
        System.out.println(circulo.calcularPerimetro());

        System.out.println();
        circulo.imprimirObjeto();

        // sin datos del usuario
        System.out.println("==[Circulo2]==");
        Circulo circulo2 = new Circulo();
        circulo2.setDiametro(14);
        circulo2.setRadio(30);

        System.out.println("[Area del circulo]");
        System.out.println(circulo2.calcularArea());

        System.out.println();

        System.out.println("[Perimetro del circulo]");
        System.out.println(circulo2.calcularPerimetro());

        System.out.println();
        circulo2.imprimirObjeto();
    }

    /**
     * Metodo que invoca la clase Rectangulo instanciando un objeto
     * con los datos que introduce el usuario y luego hace otro objeto sin datos del usuario
     */
    public static void construirRectangulo() {
        int base = 0;
        int altura = 0;
        System.out.println("==[Rectangulo]==");
        System.out.print("Introduce la base: ");
        base = MELENDI.nextInt();
        System.out.print("Introduce la altura: ");
        altura = MELENDI.nextInt();

        Rectangulo rectangulo = new Rectangulo(base, altura);

        System.out.println("[Area del rectangulo]");
        System.out.println(rectangulo.calcularArea());

        System.out.println();

        System.out.println("[Perimetro del rectangulo]");
        System.out.println(rectangulo.calcularPerimetro());

        System.out.println();
        rectangulo.imprimirObjeto();

        // sin datos del usuario
        System.out.println("==[Rectangulo2]==");
        Rectangulo rectangulo2 = new Rectangulo();
        rectangulo2.setAltura(20);
        rectangulo2.setBase(12);

        System.out.println("[Area del rectangulo]");
        System.out.println(rectangulo2.calcularArea());

        System.out.println();

        System.out.println("[Perimetro del rectangulo]");
        System.out.println(rectangulo2.calcularPerimetro());

        System.out.println();
        rectangulo2.imprimirObjeto();
    }

    /**
     * Metodo que invoca la clase TrianguloEquilatero instanciando un objeto
     * con los datos que introduce el usuario y luego hace otro objeto sin datos del usuario
     */
    public static void construirTriangulo() {
        int base = 0;
        int altura = 0;
        int lado = 0;
        // con datos del usuario
        System.out.println("==[Triangulo Equilatero]==");
        System.out.print("Introduce la base: ");
        base = MELENDI.nextInt();
        System.out.print("Introduce la altura: ");
        altura = MELENDI.nextInt();
        System.out.print("Introduce la medida de los lados: ");
        lado = MELENDI.nextInt();

        TrianguloEquilatero triangulo = new TrianguloEquilatero(base, altura, lado);

        System.out.println("[Area del triangulo]");
        System.out.println(triangulo.calcularArea());

        System.out.println();

        System.out.println("[Perimetro del triangulo]");
        System.out.println(triangulo.calcularPerimetro());

        System.out.println();
        triangulo.imprimirObjeto();

        // sin datos de usuario
        System.out.println("==[Triangulo2]==");
        TrianguloEquilatero triangulo3 = new TrianguloEquilatero();
        triangulo3.setAltura(20);
        triangulo3.setBase(12);
        triangulo3.setLado(6);

        System.out.println("[Area del triangulo]");
        System.out.println(triangulo3.calcularArea());

        System.out.println();

        System.out.println("[Perimetro del triangulo]");
        System.out.println(triangulo3.calcularPerimetro());

        System.out.println();
        triangulo.imprimirObjeto();

        // si se intenta dividir por 0
        System.out.println("==[Triangulo3]==");
        System.out.println("Espera un mensaje por stderr...");
        TrianguloEquilatero triangulo2 = new TrianguloEquilatero();
        triangulo2.setAltura(0);
        triangulo2.setBase(0);
        triangulo2.setLado(6);

        System.out.println(triangulo2.calcularArea());

    }

}
