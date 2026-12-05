package figurasGeometricas;

public class TrianguloEquilatero {

    private int base;
    private int altura;
    private int lado;

    public static int contadorObjetos = 0;

    public TrianguloEquilatero(int base, int altura, int lado) {
        this.base = base;
        this.altura = altura;
        this.lado = lado;
        contadorObjetos++;
    }
    public TrianguloEquilatero() {
        this.base = 10;
        this.altura = 24;
        contadorObjetos++;
    }

    public int calcularArea() throws Exception{
        int area = 0;
        // a ver si va a dividir entre 0 tu
        try {
            area = (this.base * this.altura) / 2;
        } catch (Exception e) {
            throw new Exception("Ha ocurrido un error calculando el area del triangulo: " + e.getMessage());
        }
        return area;
    }
    public int calcularPerimetro() {
        return this.lado * 3;
    }

    public void imprimirObjeto() {
        System.out.println("===[Información de la clase " + getClass().getSimpleName() + "]===");
        System.out.println("Variable base (private, int): " + this.base);
        System.out.println("Variable altura (private, int): " + this.altura);
        System.out.println("Variable lado (private, int): " + this.lado);
    }

    // getters y setters
    public int getBase() { return this.base; }
    public void setBase(int base) { this.base = base; }

    public int getAltura() { return this.altura; }
    public void setAltura(int altura) { this.altura = altura; }

    public int getLado() { return this.lado; }
    public void setLado(int lado) { this.lado = lado; }
}
