package ejercicio9;


import java.util.Scanner;

/**
 * pide que pongas una fecha, si corresponde con navidad
 * te felicita diciendo "Ho Ho Ho Feliz Navidad!"
 *
 * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
 * @since 09/11/2026
 **/

public class FechaNavideña {
    public static void main(String[] args) {
        // zona de datos
        Scanner melendi = new Scanner(System.in);
        int dia = 0;
        int mes = 0;

        // zona de instrucciones
        System.out.print("Pon un dia: ");
        dia = melendi.nextInt();

        if ( dia > 31 || dia < 1 ) {
            System.err.println("Dia no valido");
            return;
        }

        System.out.print("Pon un mes: ");
        mes = melendi.nextInt();

        if ( mes > 12 || mes < 1 ) {
            System.err.println("Mes no valido");
            return;
        }

        melendi.close();

        if ( dia == 25 && mes == 12 ) {
            System.out.println("Ho Ho Ho Feliz Navidad!");
        } else {
            System.out.println("Hoy es el dia " + dia + " del mes " + mes);
        }

        System.out.println("Bye!!!");
        System.out.println("""
                Y la luna brindando por ellas
                Las más bellas, las botellas
                Y la noche pasando de todo
                y los coches, picándose, quemando ruedas
                Y en el barrio más disparos
                Que en un espagueti western
                Y los gatos más que pardos
                Son celestes
                
                Auditoría: Melendi
                """);
    }
}
