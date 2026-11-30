package ejercicio6;

public class Circunferencia {
    static final double PI = 3.141692;

    public static void main(String[] args) {
        // datros
        int radio = 3;

        // instruccioens
        double perimetro = 2 * PI * radio;
        double area = PI * radio * radio;

        System.out.println("area = " + area);
        System.out.println("perimetro = " + perimetro);
    }
}