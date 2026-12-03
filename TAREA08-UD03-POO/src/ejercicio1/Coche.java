package ejercicio1;

// aurilla de javadoc
/**
 * Clase para crear un objeto coche que toma como argumentos {@code marca, modelo, año}<br>
 * Sus metodos son: <br>
 * <ul>
 *     <li>{@code void acelerar}: Syso que muestra la onomatomeya de acelerar</li>
 *     <li>{@code void frenar}: Syso que muestra la onomatopeya de frenar</li>
 *     <li>{@code String getInfo}: Retorna un string con los valores de las variables globales de la clase</li>
 * </ul>
 * @author Javier Rodríguez-Alarcón - <a href="mailto:9602488@alumnos.ufv.es">9602488@alumnos.ufv.es</a>
 * @since 03 December 2026
 */
public class Coche {

    private String marca;
    private String modelo;
    private int anio;

    /**
     * Constructor de la clase {@code Coche} <br>
     * Crear una nueva insancia de {@code Coche} con los argumentos especificados
     *
     * @param marca {@code String} La marca del coche
     * @param modelo {@code String} El modelo del coche
     * @param anio {@code int} Año del coche
     * @author Javier Rodríguez-Alarcón - <a href="mailto:9602488@alumnos.ufv.es">9602488@alumnos.ufv.es</a>
     * @since 3 Diciembre 2026
     */
    public Coche(String marca, String modelo, int anio) {
        this.anio = anio;
        this.marca = marca;
        this.modelo = modelo;
    }

    /**
     * Syso con la onomatopeya de acelerar
     */
    public void acelerar() {
        System.out.println("brum brrrrrum (acelerando)");
    }

    /**
     * Syso con la onomatopeya de frenar
     */
    public void frenar() {
        System.out.println("(onomatopeya de frenar) frenandou");
    }

    /**
     * Proporciona informacion del coche
     * @return Una cadena de texto con {@code marca, modelo, anio}
     */
    public String getInfo() {
        return "Marca: " + marca + ", modelo: " + modelo + ", año: " + anio;
    }

    // getters y setters

    public int getAnio() { return anio; }

    public String getMarca() { return marca; }

    public String getModelo() { return modelo; }

    public void setAnio(int anio) { this.anio = anio; }

    public void setModelo(String modelo) { this.modelo = modelo; }

    public void setMarca(String marca) { this.marca = marca; }

}
