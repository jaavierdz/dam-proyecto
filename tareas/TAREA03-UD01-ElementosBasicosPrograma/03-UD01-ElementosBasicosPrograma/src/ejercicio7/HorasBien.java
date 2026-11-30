package ejercicio7;

public class HorasBien {
    public static void main(String[] args) {
        // Datos
        int tiempo = 0;
        int aux = 0;
        int horas = 0, minutos = 0, segundos = 0;

        // Instrucciones

        // Se simula una entrada
        tiempo = 3690;

        // operamos
        horas = tiempo / 3600;
        aux = tiempo % 3600;
        minutos = aux / 60;
        segundos = aux % 60;

        // Mostrar el resultado
        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundos);
        System.out.println("Bye!!!");
    }
}
