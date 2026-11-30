package ejercicio7;

public class HorasYTal {
    // Hola no se si he entendido este ejercicio bien asi que te lo voy a poner de las dos formas que lo he interpretado
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("caso 1:\n");
            caso1();
            System.out.println("\ncaso 2:");
            caso2();
            System.out.println("Bye!!!");
        } catch (ArithmeticException e) {
            System.out.println("Errorcin: " + e.getMessage() + " " + e.getStackTrace());

        }

    }

    @SuppressWarnings("all")
    static void caso1(){
        // ZonaGemelos de datos
        final int t = 3690; // en segundos

        // instrucciones
        int sanizar = t > 0 ? t : 3600;
        int minutos = sanizar / 3600;
        int horas = minutos / 60;
        int segundos = sanizar % 60;


        // como t ya esta en segundos no hace falta calcularlo
        System.out.println("horas = " + horas);
        System.out.println("minutos = " + minutos);
        System.out.println("segundos = " + segundos);
    }

    @SuppressWarnings("all")
    static void caso2() {
        // datos
        final int t = 3661;

        // instrucciones
        int horas = t / 3600;
        int minutos = (t % 3600) / 60;
        int segundos = t % 60;
        System.out.println("horas = " + horas);
        System.out.println("minutos = " + minutos);
        System.out.println("segundos = " + segundos);


    }
}
