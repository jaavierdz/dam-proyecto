package ejercicio3;


public class IntercambiarDatos {
    public static void main(String[] args) {
        // datos

        String a = "Hola";
        String b = "Adios";
        String tmp = "";

        // verbose
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        
        System.out.println("=========");
        
        // aqui se hace la magia
        tmp = a;
        a = b;
        b = tmp;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
}