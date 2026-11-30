package ejercicio7;

/**
 * 
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 22/10/2026
 */


public class HorasBien {
	
	// zona de constantes
	public final static int SEGSxHORA = 3600;
	public final static int SEGSxMIN = 60;
	
    public static void main(String[] args) {
        // Datos
        int tiempo = 0;
        int aux = 0;
        int horas = 0, minutos = 0, segundos = 0;

        // Instrucciones
        // Se simula una entrada
        tiempo = 3690;
        // operamos
        horas = tiempo / SEGSxHORA;
        aux = tiempo % SEGSxHORA;
        minutos = aux / SEGSxMIN;
        segundos = aux % SEGSxMIN;

        // Mostrar el resultado
        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundos);
        System.out.println("Bye!!!");
    }
}
