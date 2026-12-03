package ejercicio1;

public class Coche {

    private String marca;
    private String modelo;
    private int anio;

    /**
     * Constructor de la clase {@code Coche} <br>
     * Crea una nueva insancia de {@code Coche} con los argumentos especificados
     *
     * @param marca {@code String} La marca del coche
     * @param modelo {@code String} El modelo del coche
     * @param anio {@code int} Año del coche
     * @author Javier Rodríguez-Alarcón <9602488@alumnos.ufv.es>
     * @since 3 Diciembre 2026
     */
    public Coche(String marca, String modelo, int anio) {
        this.anio = anio;
        this.marca = marca;
        this.modelo = modelo;
    }

    public void acelerar() {
        System.out.println("brum brrrrrum (acelerando)");
    }

    public void frenar() {
        System.out.println("(onomatopeya de frenar) frenandou");
    }

    public int getAnio() { return anio; }

    public String getMarca() { return marca; }

    public String getModelo() { return modelo; }

    public void setAnio(int anio) { this.anio = anio; }

    public void setModelo(String modelo) { this.modelo = modelo; }

    public void setMarca(String marca) { this.marca = marca; }

}
