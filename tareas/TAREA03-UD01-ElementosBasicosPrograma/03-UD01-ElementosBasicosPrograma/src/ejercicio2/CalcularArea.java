package ejercicio2;

public class CalcularArea {
    static final double PI = 3.141692;
    
    public static void main(String[] args) {
        // datos
        int  radio = 4; // en cm
        
        // instrucciones
        double area = PI * radio * radio;
        System.out.println("area = " + area);
    }
}
