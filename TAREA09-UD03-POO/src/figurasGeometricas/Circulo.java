package figurasGeometricas;

public class Circulo {
    private int diametro;
    private int radio;
    private final double PI = 3.1416;

    public static int contadorObjetos = 0;

    public Circulo(int diametro, int radio) {
        this.diametro = diametro;
        this.radio = radio;
        contadorObjetos++;
    }

    public Circulo() {
        this.radio = 24;
        this.diametro = 15;
        contadorObjetos++;
    }

    private int calcularPerimetro() {
        // si se conoce el diametro pero no el radio
        if (this.radio == 0) {
            return (int) PI * this.diametro;
        }
        // con el radio
        return  2 * (int) PI * radio;
    }

    private int calcularArea() {
        // si se conoce el diametro pero no el radio
        if (this.radio == 0) {
            this.radio = this.diametro / 2;
            return (this.radio * this.radio) * (int) PI;
        }
        // con el radio
        return (this.radio * this.radio) * (int) PI;
    }

    public void imprimirObjeto() {

        System.out.println("===[Información de la clase " + getClass().getSimpleName() + "]===");
        System.out.println("Variable diametro (private, int): " + this.diametro);
    }

    // getters & setters
    public int getDiametro() {
        return diametro;
    }

    public void setDiametro(int diametro) {
        this.diametro = diametro;
    }

    public int getRadio() { return radio; }
    public void setRadio(int radio) { this.radio = radio; }

    public int getPerimetro() { return calcularPerimetro(); }
    public int getArea() { return calcularArea(); }
}
