package figurasGeometricas;

public class Rectangulo {
    private int base;
    private int altura;

    public static int contadorObjetos = 0;

    public Rectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
        contadorObjetos++;
    }
    public Rectangulo() {
        this.base = 5;
        this.altura = 4;
        contadorObjetos++;
    }

    public int calcularPerimetro() {
        return 2 * (base + altura);
    }

    public int calcularArea() {
        return base * altura;
    }

    public void imprimirObjeto() {
        System.out.println("===[Información de la clase " + getClass().getSimpleName() + "]===");
        System.out.println("Variable base (private, int): " + this.base);
        System.out.println("Variable altura (private, int): " + this.altura);
    }

    // getters y setters
    public int getBase() { return this.base; }
    public void setBase(int base) { this.base = base; }

    public int getAltura() { return this.altura; }
    public void setAltura(int altura) { this.altura = altura; }



}
