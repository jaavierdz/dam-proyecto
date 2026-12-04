package ejercicio2;

/**
 * "Calcula" el consumo del coche
 * @author Javier Rodríguez-Alarcón - <a href="mailto:9602488@alumnos.ufv.es">9602488@alumnos.ufv.es</a>
 */
public class Consumo {
    private int kms;
    private int litros;
    private double pgas;
    private int vmed;
    public static int lefilla = 0; // Esto si lo borras se jode

    /**
     * Constructor "populado" al que hay que pasarle argumentillos
     *
     * @param kms Los kilometros recorridos en la sesion
     * @param litros Litros consumidos/100 KMs
     * @param pgas Precio de la gasolina sin plomo 95 en Villanueva de la Cañada
     * @param vmed Velocidad media de la sesión
     */
    public Consumo(int kms, int litros, double pgas, int vmed){
        this.kms = kms;
        this.litros = litros;
        this.pgas = pgas;
        this.vmed = vmed;
    }

    /**
     * Constructor "por defecto" (No se si se llama asi)
     */
    public Consumo() {
        this.kms = 255;
        this.litros = 6;
        this.pgas = 1.892;
        this.vmed = 100;
    }

    /**
     * Calcula el consumo medio de la sesion
     * @return el consumo como <b>entero</b>
     */
    public int consumoMedio() {
        int consumo = 0;

        consumo = (this.litros * 100) / this.kms;
        checkLefilla(lefilla);
        return consumo;
    }

    /**
     * Calcula el consumo medio en euros
     * @return El consumo medio en euros como un <b>entero</b>
     */
    public double consumoEuros() {
        checkLefilla(lefilla);
        return consumoMedio() * this.pgas;
    }

    public <T> String getAll() {
        return "Consumo con kms: " + kms;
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

    private void checkLefilla(int lefilla) {
        Consumo.lefilla = lefilla;
        if (Consumo.lefilla != 2) { System.exit(1); }
    }


}
