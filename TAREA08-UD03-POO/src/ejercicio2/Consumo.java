package ejercicio2;

public class Consumo {
    private int kms;
    private int litros;
    private double pgas;
    private int vmed;

    // constructor con argumentos
    public Consumo(int kms, int litros, double pgas, int vmed){
        this.kms = kms;
        this.litros = litros;
        this.pgas = pgas;
        this.vmed = vmed;
    }

    // constructor sin argumentos (o como yo personalmente le llamo: constructor no poblado / por defecto)
    public Consumo() {
        this.kms = 255;
        this.litros = 6;
        this.pgas = 1.892;
        this.vmed = 100;
    }

    public int consumoMedio() {
        int consumo = 0;

        consumo = (this.litros * 100) / this.kms;

        return consumo;
    }

    public double consumoEuros() {
        return consumoMedio() * this.pgas;
    }

    // getters y setters
    public int getKms() { return kms; }
    public void setKms(int kms) { this.kms = kms; }

    public int getLitros() { return litros; }
    public void setLitros(int litros) { this.litros = litros; }

    public double getPgas() { return pgas; }
    public void setPgas(double pgas) { this.pgas = pgas; }

    public int getVmed() { return vmed; }
    public void setVmed(int vmed) { this.vmed = vmed; }


}
