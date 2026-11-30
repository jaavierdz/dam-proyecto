package ejercicio4;

public class OperacionesAritmeticas {
    public static void main(String[] args) {
        // datos
        int valor1 = 12;
        int valor2 = 4;

        // instrucciones
        int suma = valor1 + valor2;
        int resta = valor1 - valor2;
        int multiplicacion = valor1 * valor2;
        int division = valor1 / valor2;
        int modulo = valor1 % valor2;
        int mayor = (valor1 > valor2) ? valor1 : valor2;

        System.out.println("mayor = " + mayor);
        System.out.println("suma = " + suma);
        System.out.println("resta = " + resta);
        System.out.println("multiplicacion = " + multiplicacion);
        System.out.println("division = " + division);
        System.out.println("modulo = " + modulo);
        System.out.println("Bye!!!"); 
    }
}